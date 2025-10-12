// Small helper to prefix API calls correctly behind sub-paths.
// Because we use a *relative* path like "api/...", this already resolves
// correctly under sub-paths. This helper is here for clarity.
const api = (p) => `api/${p.replace(/^\/+/, '')}`;

const el = (id) => document.getElementById(id);
const setText = (id, text) => (el(id).textContent = text);

function showError(msg) {
    const box = el('error');
    box.textContent = msg;
    box.classList.remove('hidden');
}
function clearError() {
    const box = el('error');
    box.textContent = '';
    box.classList.add('hidden');
}

async function fetchRandom() {
    clearError();
    el('btn').disabled = true;
    try {
        const res = await fetch(api('quote/random'), { headers: { 'Accept': 'application/json' } });
        if (!res.ok) throw new Error(`HTTP ${res.status}`);
        const q = await res.json();
        render(q);
    } catch (err) {
        console.error('fetchRandom failed:', err);
        showError('⚠️ Could not load a quote. See console for details.');
    } finally {
        el('btn').disabled = false;
    }
}

function render(q) {
    setText('quote', `“${q.text}”`);
    setText('author', `— ${q.author}`);
}

function setupButton() {
    const btn = el('btn');
    btn.addEventListener('click', (ev) => {
        ev.preventDefault();
        fetchRandom();
    });
}

function setupSSE() {
    try {
        const es = new EventSource(api('quotes/stream'));
        es.onopen = () => {
            el('streamStatus').textContent = 'stream: on';
            el('streamStatus').className = 'badge badge--green';
        };
        es.onmessage = (ev) => {
            try {
                const data = JSON.parse(ev.data);
                render(data);
            } catch (e) {
                console.warn('Invalid SSE payload', e);
            }
        };
        es.onerror = () => {
            el('streamStatus').textContent = 'stream: reconnecting…';
            el('streamStatus').className = 'badge badge--amber';
        };
    } catch (e) {
        el('streamStatus').textContent = 'stream: unsupported';
        el('streamStatus').className = 'badge badge--red';
    }
}

function sanityProbe() {
    // Quick GET to /api/health so you can see a log on the server immediately
    fetch(api('health')).catch(() => {});
}

document.addEventListener('DOMContentLoaded', () => {
    setupButton();
    setupSSE();
    sanityProbe();
    fetchRandom(); // initial load
});