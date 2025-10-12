// --- Minimal, robust SSE toggle + manual fetch ---
// Works behind sub-paths via relative API URLs.

const api = (p) => `api/${p.replace(/^\/+/, "")}`;
const $ = (id) => document.getElementById(id);

// Keep the UI you already have:
const btn = $("btn");                 // "New quote" button
const badge = $("streamStatus");      // existing badge element (acts as toggle)
const quoteEl = $("quote");
const authorEl = $("author");

let es = null;
let streaming = false;

function render(q) {
    if (!q) return;
    quoteEl.textContent = `“${q.text}”`;
    authorEl.textContent = `— ${q.author}`;
}

async function fetchRandom() {
    try {
        const res = await fetch(api("quote/random"), { headers: { Accept: "application/json" } });
        if (!res.ok) throw new Error(`HTTP ${res.status}`);
        render(await res.json());
    } catch (e) {
        console.error("fetchRandom failed:", e);
    }
}

// Badge status helper that DOES NOT rely on specific class names you use
function setBadge(on) {
    streaming = on;
    badge.textContent = `stream: ${on ? "on" : "off"}`;
    // clean common class variants without breaking your CSS
    const variants = ["badge--green", "badge--red", "green", "red", "amber"];
    variants.forEach((c) => badge.classList.remove(c));
    // try to be compatible with both "badge green" and "badge--green" naming
    if (on) {
        badge.classList.add("badge--green");
        badge.classList.add("green");
    } else {
        badge.classList.add("badge--red");
        badge.classList.add("red");
    }
}

function connectStream() {
    if (es) es.close();
    es = new EventSource(api("quotes/stream"));
    es.onopen = () => setBadge(true);
    es.addEventListener("quote", (ev) => {
         try {
             const q = JSON.parse(ev.data);
             render(q);
         } catch (e) {
             console.warn("Bad SSE payload", e);
         }
    });
    es.onerror = () => {
        // network hiccup or tab background policy; close & show "off"
        if (es) {
            es.close();
            es = null;
        }
        setBadge(false);
    };
}

function disconnectStream() {
    if (es) {
        es.close();
        es = null;
    }
    setBadge(false);
}

function toggleStream() {
    streaming ? disconnectStream() : connectStream();
}

// Wire up events (no layout or style changes)
btn?.addEventListener("click", (e) => {
    e.preventDefault();
    fetchRandom();
});
badge?.addEventListener("click", (e) => {
    e.preventDefault();
    toggleStream();
});
badge?.addEventListener("keydown", (e) => {
    if (e.key === "Enter" || e.key === " ") {
        e.preventDefault();
        toggleStream();
    }
});

// Initial: manual mode (stream off), fetch one quote for display
setBadge(false);
fetchRandom();