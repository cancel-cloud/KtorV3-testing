package dev.lukas.service

import dev.lukas.model.Quote
import kotlin.random.Random

class QuoteService {
    private val quotes = listOf(
        Quote(1, "Simplicity is the soul of efficiency.", "Austin Freeman"),
        Quote(2, "Programs must be written for people to read.", "Harold Abelson"),
        Quote(3, "First, solve the problem. Then, write the code.", "John Johnson"),
        Quote(4, "Make it work, make it right, make it fast.", "Kent Beck"),

        // Family Guy–style humorous quotes
        Quote(5, "If life had patch notes, I'd still ignore the update.", "Peter Griffin"),
        Quote(6, "Some days you're the chicken, other days you're the nugget.", "Stewie Griffin"),
        Quote(7, "I didn’t fail; I just discovered a new way to ruin things faster.", "Peter Griffin"),
        Quote(8, "Love is just friendship with Wi-Fi.", "Brian Griffin"),
        Quote(9, "You can’t fix stupid, but you can put a tie on it.", "Lois Griffin"),
        Quote(10, "If sarcasm burned calories, I'd be invisible by now.", "Meg Griffin"),
        Quote(11, "The early bird gets the worm, but the second mouse gets the cheese.", "Peter Griffin"),
        Quote(12, "Don’t worry, I’ve got a plan. Step one: panic.", "Chris Griffin"),
        Quote(13, "Money can’t buy happiness, but it can buy a big TV, and that’s close enough.", "Peter Griffin"),
        Quote(14, "I put the ‘pro’ in procrastinate.", "Brian Griffin"),
        Quote(15, "Common sense is like deodorant. The people who need it most never use it.", "Lois Griffin"),
        Quote(16, "If it looks dumb but works, it’s still dumb. Let’s be honest.", "Stewie Griffin"),
        Quote(17, "I’m not lazy, I’m on energy-saving mode.", "Peter Griffin"),
        Quote(18, "Why chase dreams when naps are free?", "Meg Griffin"),
        Quote(19, "Life’s short. Order dessert first and regret nothing.", "Lois Griffin"),
        Quote(20, "Behind every great man is a woman facepalming.", "Lois Griffin"),
        Quote(21, "I tried adulting once. Worst five minutes of my life.", "Peter Griffin"),
        Quote(22, "If at first you don’t succeed, call it version 1.0.", "Brian Griffin"),
        Quote(23, "I have mixed drinks about feelings.", "Peter Griffin"),
        Quote(24, "Silence is golden—unless you have kids. Then it’s suspicious.", "Lois Griffin"),
        Quote(25, "Running from responsibility is my cardio.", "Peter Griffin"),
        Quote(26, "If ignorance is bliss, I must be a philosopher.", "Chris Griffin"),
        Quote(27, "Sometimes I talk to myself. It’s the only intelligent conversation I get.", "Stewie Griffin"),
        Quote(28, "Patience is a virtue I’ll learn later.", "Meg Griffin"),
        Quote(29, "The secret to happiness? Lower expectations.", "Brian Griffin"),
        Quote(30, "Reality called. I hung up.", "Peter Griffin"),
        Quote(31, "I’m not arguing. I’m just passionately explaining why I’m right.", "Stewie Griffin"),
        Quote(32, "Teamwork means doing what I say.", "Lois Griffin"),
        Quote(33, "I tried being normal once. It was awful.", "Peter Griffin"),
        Quote(34, "Coffee: because murder is illegal.", "Lois Griffin"),
        Quote(35, "Don’t follow your dreams—hit snooze instead.", "Meg Griffin"),
        Quote(36, "The road to success is under construction. Probably forever.", "Brian Griffin"),
        Quote(37, "I’m not lazy. I’m just highly motivated to do nothing.", "Peter Griffin"),
        Quote(38, "Smile. It confuses people.", "Stewie Griffin"),
        Quote(39, "I’m fluent in three languages: English, sarcasm, and coffee.", "Brian Griffin"),
        Quote(40, "If life gives you lemons, make a mess and blame the kids.", "Lois Griffin"),
        Quote(41, "My diet plan: make coffee nervous.", "Peter Griffin"),
        Quote(42, "I came, I saw, I made it awkward.", "Meg Griffin"),
        Quote(43, "The universe is expanding just to get away from us.", "Stewie Griffin"),
        Quote(44, "Some heroes wear capes. Others wear yesterday’s sweatpants.", "Peter Griffin"),
        Quote(45, "Don’t look for meaning in life. It’s probably in the lost and found.", "Brian Griffin"),
        Quote(46, "I’d agree with you, but then we’d both be wrong.", "Stewie Griffin"),
        Quote(47, "When nothing goes right, go left—and get snacks.", "Lois Griffin"),
        Quote(48, "If you can’t dazzle them with brilliance, distract them with nonsense.", "Peter Griffin"),
        Quote(49, "To err is human. To blame someone else is management.", "Brian Griffin"),
        Quote(50, "Confidence is just ignorance with better posture.", "Stewie Griffin"),
        Quote(51, "Why fit in when you can stand out awkwardly?", "Meg Griffin"),
        Quote(52, "I don’t trip. I test gravity… regularly.", "Chris Griffin"),
        Quote(53, "Some days you’re the windshield; some days you’re the bug.", "Peter Griffin"),
        Quote(54, "The only thing I excel at is Excel.", "Brian Griffin"),
    )


    fun random(): Quote = quotes[Random.nextInt(quotes.size)]
    fun all(): List<Quote> = quotes
}