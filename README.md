# Hisaab — Money Tracker

Install on your phone in 5 minutes (same way as Sadhana 180):

1. On GitHub, create a new public repository named **Hisaab**.
2. Upload all the files in this folder: index.html, manifest.webmanifest, sw.js, the three icon-*.png files, logo.svg and this README.
3. Settings → Pages → Source: *Deploy from a branch* → Branch: **main**, folder **/ (root)** → Save.
4. After about a minute, open **https://mehulozaconnect.github.io/Hisaab/** in Chrome on your phone.
5. Chrome menu (⋮) → **Add to Home screen** → **Install**.

Installing gives Hisaab its own icon and long-press shortcuts (Add expense, Ask Hisaab, Add income, Lend & borrow, Bills due).





































## 3.18.2

- Save & new opens a clean form: no category carried over from the last entry (the date and account stay).

## 3.18.1

- Tapping the log reminder now always opens Hisaab (it could land on Dayline, which shares the same website address).

## 3.18.0 — Log reminder

- At 1 pm, 6:45 pm and 10:15 pm (change them in More › Log reminder) your phone gets "Nothing logged since …" if you haven't added anything since the last reminder. Tap it and Hisaab opens ready to add.
- Sent by the reminder service Dayline already uses, so it works while Hisaab is closed. Needs sync on.
- Replaces the Android helper app, which is no longer needed.

## Helper build 2 — simpler reminder

- The reminder now just says how many payments aren't logged yet and the total ("3 payments not logged yet · ₹555 spent since you last logged"), with **Log now**, **Later** and **Skip**.
- The preview uses your real unlogged payments; with none it says "All logged ✓". No sample items.

## 3.17.0 — Hisaab Helper for Android

- New small Android app, **Hisaab Helper** (`android/`), built by GitHub Actions into a release (`hisaab-helper.apk`).
- It reads payment notifications from bank SMS and UPI apps on the phone, keeps today's list, and at set times (1 pm, 6 pm, 9:30 pm by default) slides up a card if anything new came in.
- "Add to Hisaab" opens Hisaab with those payments ready to check and save; ones already added are unticked.
- Categories are now filled only from your own past entries, never from generic guesses.

## 3.16.0
- Reflection (replaces Month review): for any month or year — a saved-% ring with earned / spent / saved, where you overspent against your usual (bars with a usual-line), over-budget categories, small things that added up, where you did better, and your biggest expenses. The Year view adds earned vs spent for every month with your best and costliest month.
- A "Your <month> in review" card appears on Home for the first week of each month, and "Your <year> in review" from 31 Dec to 10 Jan. It disappears once opened. Also in Analysis and More.

## 3.15.0
- One-tap logging from the Home box: when Hisaab already knows the item (amount, category from your own past entries, account), the card says "Tap ➤ to save" and the arrow saves it straight away. New or incomplete items say "tap ➤ to check" and open the form as before.

## 3.14.5
- Category order: Food & Dining and Bills & Utilities always first, then the rest by how often you've used them in the last 6 months (re-ordered as your habits change). Sub-categories stay A–Z.

## 3.14.4
- All categories and sub-categories are kept in alphabetical order (A–Z), existing ones and any you add later, everywhere they are listed.

## 3.14.3
- Amount pad: the big button is always Done — it never saves the entry by itself, even when a category is already chosen. Save only from the Save / Save & new buttons at the bottom.

## 3.14.2
- Amount pad: tapping Done slides the pad down and shows the full form (no category list popping up next).

## 3.14.1
- The add screen opens as the plain full form — no number pad or picker pops up by itself. Tap Amount to type (with = for sums), tap Category to choose.

## 3.14.0
- The full form (amount, category, paid from, date, item / paid to, notes, more options) is now the default add screen. New entries open with the number pad, your usual items and accounts ready; the = key (highlighted) works out sums like 120 + 24.
- "Item / paid to" in the full form also picks the category from your own past entries as you type (e.g. tea powder → Groceries).

## 3.13.0 – 3.13.1
- Home: new "Your money" row — Cash in wallet, In bank, Card dues (tap for every account).
- Adding an entry: categories are only filled in from your own past entries, never generic guesses. Type in "What did you buy?" and Hisaab picks the category and sub-category from things you've logged before (e.g. "tea powder" → Groceries), keeping the keyboard up; it refines as you type. Matching items also appear under the box for one tap, your usual items (by time of day) sit below, and the full category list is behind "Not in the list? Choose a category".

## 3.12.0
- Add-entry screen: a "What did you buy?" box now sits right under the amount (e.g. tea powder, milk, DMart), always visible above the keypad. Typing a name you've used before fills the category for you.
- New "Save & new" button next to Add expense: saves and opens a fresh entry with the same account, category, sub-category and date — just type the next amount and item.

## 3.11.3
- A synced device that never set up Google Drive (e.g. the laptop) no longer shows the daily backup reminder — the phone keeps making the backup and sync keeps the data in the cloud.

## 3.11.2
- Home › Next 7 days: the "bills, EMIs, salary" caption is now an "All bills & EMIs ›" button that opens the full list.
- Tapping or long-pressing text anywhere no longer selects it (no more Google search pop-ups); typing boxes still work normally.

## 3.11.1
- Add-entry screen: rows no longer squash into each other. Paying a credit card, the Bill left / Minimum / All outstanding buttons now sit cleanly under the amount instead of behind the Note box.

## 3.11.0
- Laptop dashboard: Analysis opens on a new Dashboard tab on wide screens — headline numbers with 7-month bars, money in vs out with saving %, where it went (ring chart, click for details), 6-month spending calendar, when you spend (weekday × time of day), top payees, budgets with today's pace line, and 6-month trends for your top categories. Phone unchanged.
- The installed app can now turn sideways (orientation: any), for laptops and tablets.

## 3.10.1
- Restored the offline service worker (it had been left empty since 3.8.3), so Hisaab opens without internet again.

## 3.10.0
- Laptop layout: on wide screens Hisaab becomes a full-screen app with a side bar (logo, Add entry, Home, Transactions, Analysis, Budgets, More, profile and sync status). Home shows the summary and trend on the left and cards on the right; forms open as centred windows. Press N to add an entry. The phone layout is unchanged.

## 3.9.2
- Sync: if the laptop (or any empty device) turns on sync before the phone, the phone's real entries now win when it joins — no "replace" prompt, nothing lost. The welcome screen closes once sync is on.

## 3.9.1
- Sync sign-in: Google's window now opens straight from your tap (the sign-in code loads in advance), so browsers no longer block it. If one still does, Hisaab says so instead of doing nothing.

## 3.9.0
- Phone & laptop sync: More › your name › "Turn on sync". Sign in with Google and Hisaab keeps the same entries, accounts, categories, budgets, EMIs, bills, goals and profiles on every device, live. Uses the Firebase project Dayline already uses (its own section, readable only by your account). On a new laptop, the welcome screen has "I use Hisaab on my phone: sync it here". Bill photos, PIN and theme stay on each device.
- Autopay entries now get a fixed ID, so two synced devices can't record the same autopay twice.

## 3.8.3
- Category breakdown: tap "Select to add up" (or long-press an entry), then tick any entries to see how many you picked and their total at the bottom. Done clears it.

## 3.8.2
- Analysis › "This month vs your usual": tap any category to open its full breakdown — this month vs usual, a month-by-month bar, spending by sub-category, and every entry (biggest first, tap to edit). EMIs, bills and one-offs are listed separately. Long-pressing these rows no longer selects the text.

## 3.8.1
- One-screen entry: only your 4 most-used accounts show (+N more for the rest). New "Find item" box searches every category and sub-category at once (type "butt" → Butter · Food & Dining), and a Recent row shows your last 8 items for one tap. The Paid to / note box no longer gets cut off and scrolls into view when tapped.

## 3.8.0
- Home summary card: the week bars and text lines are replaced by a month trend chart — your day-to-day spending building up through the month (solid), where it is heading by month-end (dotted), and your plan or usual month as the line to stay under. Under it, four numbers: Spent, Forecast, Plan/Usual, Saving %. Forecast and Saving turn red/orange when off track.
- The forecast compares day-to-day spending with your day-to-day plan; Saving uses your usual income when this month's salary isn't in yet. The separate "Kept" card is removed.

## 3.7.2
- Removed Tap to add from Home.
- Home summary card now has a dashed line on the week bars for your daily allowance (or usual day), and three money-health lines under it: month-end forecast against budget (including bills and EMIs still due), how much of your income you'd save, and this week's daily pace against your allowance with a target for the coming days when you're over.

## 3.7.1
- Tap to add now suggests items (your sub-categories, e.g. Milk, Fruits, Vegetables, Tea), not shops or apps (Blinkit, a chemist). Ranked by the time and weekday you usually log them in past entries. EMIs and investments are left out. One tap saves the item with its usual amount and account, without a shop name.

## 3.7.0
- New Home, one-screen entry, Tap to add, keypad picks and typing preview are now always on. The Quick entry switches and Customise Home are removed from More.
- One-screen entry: after picking a sub-category the page glides back up to the amount; tapping Change glides down to the list. Your chosen sub-category always stays visible in the list.

## 3.6.3
- One-screen entry with long sub-category lists: shows your 8 most-used (and usual-for-now) first, "+N more" for the rest, and a search box to type a few letters (e.g. "but" → Butter). After picking, the list folds to your choice with Change.

## 3.6.2
- One-screen entry: accounts, categories and sub-categories now wrap onto lines, so everything is visible without sliding sideways. After you pick a category, the list folds to just that one (with Change) and its sub-categories show right below. Slightly smaller keypad so "Paid to" stays visible.

## 3.6.1 — One-screen entry
- Replaces the sentence-style screen (same switch: More › Quick entry › One-screen entry).
- Date and time on top; Expense / Income / Transfer; account chips; big amount; category chips (your usual ones first); sub-category chips; optional Paid to; keypad always visible; one Add button. No pop-up panels.
- "More options" opens the full form for photo, repeat, split, notes and the rest.

## 3.6 — Sentence entry and New Home (both optional, in More › Quick entry)
- Sentence style entry screen: "I spent ₹__ on __ from __ at __ on __". Tap any blank to fill it; empty blanks are dashed. Works for expense, income ("I got…") and transfer ("I moved…").
- New Home layout: greeting and date, today's everyday spending with a ring against today's allowance (or a usual day), this week's bars, the month against budget with a pace marker, swipeable cards (daily average, next bill, share of income kept), one alert or tip, the next 7 days of bills/EMIs/salary, then Tap to add and Today. EMIs and bills paid today are shown separately, not mixed into today's number.

## 3.5 — Quick entry (optional, all off until switched on in More › Quick entry)
- Tap to add on Home: one small sideways row of what you usually log at this time and on this day, learned from the last 4 months (time of entry, day of week). Saturday groceries come up on Saturdays, morning things in the morning; something already logged today drops down. Tap to save, hold to change the amount. Hide any pick from "Usual … picks".
- Usual picks on the keypad: category and account shortcuts above the number keys, and the Done key becomes Save once a category is picked.
- Preview while typing: shows how a one-line entry will be read (amount, payee, category, account, date) before you press go.

## 3.4.3
- Removed the Undo button after saving. To remove an entry, tap it in Transactions and delete it.

## 3.4.2
- Messages no longer cover the keypad: while the add form is open they show at the top of the screen.
- "Save & new" shows a short "saved" note with no Undo button. Undo appears only after a plain Save, for 4 seconds.

## 3.4.1 — Fix: entries disappearing
- After the Undo message faded, its button stayed invisible but tappable just above the one-line box. A later tap there silently undid an earlier entry. Fixed: the button goes away with the message, Undo works only for 10 seconds, and it only ever removes the entry it belongs to.

## 3.4 — Analytics
- Analysis has three tabs: Overview, Trends, Payees.
- Overview opens with "What stands out": spending vs the same days last month, the everyday category that rose or fell most, your most frequent payee, small spends under ₹200, biggest single spend, weekend vs weekday, share of income kept.
- Trends: last 12 months of spending with your usual month, this year vs last year, fixed / needs / wants by month with wants % and % kept, and a 6-month trend line for every category (tap for sub-categories).
- Payees: where the money goes by shop or person, with how often, average per visit and share of spending.

## 3.3 — Clean lines
- New look: no boxes, thin dividing lines, more space, one accent colour. Works in every theme, including the dark ones.
- Undo button right after you save an entry.
- Transactions: future and scheduled entries now sit in a "Coming up" section at the top, soonest first.
- Analysis: "Where it went" comes before Net worth over time.
- Loan planner uses your EMI plan (EMI, rate and EMIs left) when a loan has one.
- More tab grouped into Set up, Plan & save, Look back, Data & app.

## New in 3.2: a budget that plans itself and helps you save
Open the **Budgets** tab.
- **Plan my budget.** Hisaab looks at your last 3 months (money in, fixed costs like rent, EMIs, insurance and SIPs, and everyday spending), you pick how much to save (10–30%), and it sets a limit for every category. It keeps essentials (rent, bills, groceries, school, health) and cuts wants: anything else, such as food delivery, eating out, shopping, cabs, outings, astrology and other personal services. A one-off splurge or a month far above your usual (for example ₹18,000 on astrology in October) is named and given a realistic limit instead of being treated as normal, even when you already meet your savings goal. Pick a savings goal and the savings are shown filling it up.
- **Left to spend this week.** Your everyday budget becomes a weekly allowance that resets every Monday, with a bar for each day and how much you can spend per day for the rest of the week.
- **Needs vs wants** for the last 30 days.
- **Saving challenges** from your own spending: no food delivery Mon–Thu, chai and snacks under a daily limit, a weekly shopping limit, auto or metro instead of short cab rides. Each shows a tick for every day you kept it, your streak, and the money saved. Late fees and overlapping subscriptions are pointed out too.
- **A nudge before you spend.** When a new expense breaks a challenge, goes over a budget, uses up the week's allowance or is the 5th order from the same place this month, the entry screen says so and offers **I'll skip it**.
- **Weekly check-in** on Sunday: what went well, what to watch, next week's allowance and bills, and a button to move what you didn't spend into your goal.
- **Monthly recalibration** in the first days of each month: last month's result against your goal, and budgets lowered where you came in under two months running or set to a realistic level where you kept going over, each with its reason. Nothing changes until you tap **Accept changes**.

## New in 3.1: exact credit card statements
- On a card's bill date, Home shows **"ICICI CREDIT CARD statement · Out on 14 Oct · enter the exact amount"** with an **Enter** button. Type the total (and minimum, if you like) from the statement, SMS or card app, and Hisaab uses that exact amount for the bill, due date and reminders. **Use the estimate** keeps Hisaab's own calculation instead.
- If you pay an exact amount with paise (such as ₹14,897.33) before entering it, Hisaab takes that as the statement amount and marks the bill paid.
- A payment made after the last due date counts as clearing the bill. **Already paid?** on the bill strip shows the dates and payments Hisaab used, with one-tap fixes.

## New in 3.0: Big & simple
- **New look (Leaf theme).** Home now opens on one big number, what you spent today, with this month's total and a bar for every day of the month: tap any bar to see that day's total and biggest spends, then "Open day" for every entry. Change the theme any time in More › Theme.
- **Daily average box.** Shows your day-to-day spending per day this week compared with last month, for example "₹841 a day, ▼31% vs ₹1,217 in Sep". Tap it for **Your averages**: per day and per month for this week, last 7 days, this month, last month, last 3 and 6 months and this year; month by month; by quarter; by category against your usual; and which day of the week you spend the most. EMIs, investments and once-a-year payments are left out so they don't distort the averages.
- **Bills only when they need you.** A dark strip with a Pay button appears only while a bill is due or overdue (or a budget is crossed), and disappears once it's done. There is no "All clear" banner any more.
- **Type or say box at the bottom**, next to the + button, so it is always within thumb reach.
- Shortcuts, Quick add, Accounts and the rest are off Home by default; turn any of them back on with Customise Home.

## New in 2.3: a knowledge base behind one-line entries
One-line entries are now read against a built-in knowledge base of about 1,900 Indian everyday words and names:
- **About 1,430 things people buy and pay for**, in English, Hindi, Marathi and Hinglish (samosa, cutting chai, kanda, istri, light bill, school fees, agarbatti, traffic challan…), each linked to its category and sub-category.
- **About 425 shops, apps and services** (Swiggy, DMart, Uber, Jio, Adani Electricity, Apollo, PVR, IRCTC, LIC, Groww…). General stores like DMart, Amazon and Blinkit are marked, so there the item decides the category: "amazon 1299 shoes" goes to Clothing, "flipkart phone" to Electronics.
- **Income words** (salary, bonus, incentive, refund, cashback, FD interest, rent received…).
How a line is read: amount, date and account first; then the longest matching phrases ("chicken biryani", "local train pass"); the shop goes to Paid to and the thing bought to Notes; a specific shop decides the category, otherwise the main item does ("doctor fees" → Doctor). Small spelling slips ("samossa", "biriyani") are understood.
**Your own history is part of the knowledge base:** the shops you have used and the words you have written in Notes, with the categories you gave them, count before the built-in list. Any correction you save is remembered for that sentence.

## New in 2.2: smarter one-line entries
- **Shop and item are kept apart.** "idli 50 from Ramesh stall" fills Paid to **Ramesh Stall** and Notes **Idli**. Repeated words and words like local and nearby are dropped, so "coconut water 90 cash local coconut water" becomes **Coconut Water**, ₹90, Cash, Fruits & Vegetables.
- **It learns from you.** If you change what was filled in (say, Paid to "Coconut vendor") and save, the same words fill in your version every time after that.
- **Claude reads your entries (optional).** If you have connected Claude (Ask AI › ⚙), one-line entries are understood by Claude: it works out the shop, the item, the category, the account and the date from plain Hindi, English or Hinglish, using your own accounts and categories. About 20 paise an entry. If Claude can't be reached, Hisaab fills it in by itself. Switch it off in the same ⚙ screen.

## New in 2.1: a calmer Home
Home now shows only what you need day to day: the one-line entry box, **this month's spending** (with what is left in your budget per day), one **Needs attention** card, shortcuts, today's entries, quick add and your accounts.
- **Needs attention** gathers overdue and upcoming bills, budgets you have crossed, spending above your usual, and warranties ending, in one place. It shows the top 3; tap **See all** for the rest with Pay buttons. When nothing needs you, it just says **All clear**.
- Credit cards and loans are folded into one **Cards & loans** tile under Accounts. Tap it to see each one.
- Net worth, Last 7 days, Goals, Running EMIs and Lend & borrow are off Home by default. Switch any of them back on with **Customise Home** at the bottom of Home. Net worth over time is always in Analysis.

## New in 2.0
- **One-line entries, typed or spoken.** The box at the top of Home takes a whole entry in one line: type or say "450 Swiggy yesterday on card" and the amount, shop, category, date and account are filled in for you. Check it and tap Save. It understands "kal", "aaj", "parso", "3 days ago", "on 5th", "12 oct", weekdays, "8pm", "1.5k", "2 lakh", "cash", "card", "UPI" and your account names, "received 50000 salary", "atm withdrawal 3000", "paid card bill 20000" #tags, account numbers ("from RBL account 1785", "card xx4321": fill in **Last 4 digits of account or card** on each account under More › Accounts) and everyday food like idli, dosa, vada pav, poha, samosa, thali and atta. Put several in one line ("chai 30 and auto 80, lunch 250") and each one opens in turn, or tap **Save all**. Tap the mic to speak (Chrome on Android).
- **Split a bill.** On a new entry, tap **Split bill** to share one payment between categories, for example ₹2,500 at DMart as ₹1,800 Groceries and ₹700 Household. The rest stays in the first category.
- **Trips and tags.** **Trip tag** on an entry adds a tag such as "Goa trip". Start **trip mode** (More › Trips & tags, or the Trips button on Home) with a name and an end date, and every new entry is tagged until then. Tap a tag to see its total, the spend per day, a split by category and every entry.
- **Last month in review.** In the first 10 days of a month, Home shows a card for last month: earned, spent, saved, the biggest changes, and what went over budget. Open any month's review from Analysis.
- **Month calendar.** Each day shows how much you spent (darker means more spent), with a dot on days a bill is due. Tap a day to see its entries. No-spend days are counted. Open it from Home or the calendar button on Transactions.
- **Net worth over time.** The Net worth card shows the change this month and a small chart; Analysis shows the full chart for the last 12 months.
- **Subscriptions.** Lists every subscription and repeating bill, with the monthly and yearly cost. Hisaab also finds ones you have not set up as bills (Netflix, Spotify, gym and so on) from your entries.
- **Warranties.** Tap **Warranty** on a purchase (6 months to 5 years, or your own date). Home reminds you 30 days before it ends, and More › Warranties lists them all. Attach the bill photo to the same entry so it is handy for a claim.
- **Cash check.** Count the cash in your wallet, type it in, and Hisaab shows the difference. One tap adds the gap as a "Cash check" expense (or income, if you have more than Hisaab thinks), or corrects the opening balance instead. It works for bank accounts too.
- **Loan prepayment planner.** Pick a loan (or type one in), add a one-time prepayment or extra each month, and see the interest saved and how many months earlier it ends, or switch to see how much lower the EMI would be if you keep the same end date.
- **Customise Home.** At the bottom of Home, tap **Customise Home** to hide sections or move them up and down.
- **New look.** Bolder colours, larger text and more space between sections.

## Sign in with Google
More › the card at the top (or tap the profile name under "Hisaab" on Home) › **Sign in with Google**. Hisaab then saves your data, every profile included, to your own Google Drive (folder "Hisaab Backups"). On a new phone or laptop, open Hisaab, tap **Sign in with Google to bring my data back**, and everything returns.
- The first time needs the one-time Google setup described under "Where your data lives" (about 5 minutes on a laptop). On another device, just paste the same Client ID: copy it from More › Profiles & sign-in › Copy Client ID.
- Google lets a web app stay signed in for an hour at a time. While it is, every change is saved to Drive automatically; after that, the daily reminder on Home gives you a one-tap **Save to Google Drive**.
- There is no sign-up with email and password. That would need a server holding your financial data; with Google sign-in your data stays only on your phone and in your own Drive.

## Profiles (Personal, Office…)
Tap the profile name under "Hisaab" on Home › **New profile**. Each profile is a separate set of books with its own accounts, categories, budgets, goals and entries, for example "Personal" and "Office". Switch any time from the same place. Backups, the daily safety copy and Google Drive saves include every profile. Erase all data only erases the profile you are in.

## Where your data lives
Everything is stored on the phone, inside Hisaab. Nothing is sent anywhere.
**Google Drive backup (recommended):** More → Backup & restore → *Set up Google Drive backup*, and follow the 5 steps shown (one time, on a laptop). After that, one tap backs up straight into a "Hisaab Backups" folder in your Drive, and *Restore from Google Drive* brings everything back on any phone or laptop.
Without that setup you can still use *Share backup file* (phone) and pick Drive, or *Download*. A reminder appears on Home once a day.

## Adding an entry
Tap **+**. The amount comes first, in large figures at the top, with the keypad open at the bottom.
- **Keypad**: calculator layout (7 8 9 on top) with **+ − × ÷ =** above it, **00** for quick hundreds, **C** to clear and a tall **Done** key. The **₹ INR** button in the keypad's header changes the currency (27 more, with that day's exchange rate).
- After Done, the **category picker** opens: categories on the left, sub-categories as buttons on the right. **Edit** opens your category list; **+ New** adds a sub-category on the spot.
- Below the amount, one card holds Category, Paid from, Date (with Today / Yesterday / 2 days ago) and Paid to. Tap any line to change it.
- **Bill photo** attaches a photo of the bill. **Split into EMIs** turns a purchase into monthly EMIs.
- **Repeat** makes an entry come back monthly, quarterly, half-yearly or yearly on the same date, or **Custom**: every N days, weeks, months or years (for example every 2 weeks), for things like APY, SIPs, rent, insurance or salary. Leave **Add it automatically** on for auto-debits and Hisaab adds the entry on each date; turn it off to get a reminder and tap Pay yourself. You can also set **Stop after** a number of times. Open any old entry and tap Repeat to start repeating it from there. Repeating entries are listed in More › Bills & reminders, where you can change, skip or stop them.
- **Office will repay** (expenses only) is for money you'll claim back, like a cab to a client. It stays out of your spending and budgets and shows in Lend & borrow under "Office" until you tap Settle up.
- When editing, the **copy** icon at the top makes a new entry with the same details and today's date.
- **Save** saves and closes; **Save & new** saves and opens a fresh entry straight away.
- The **bookmark** at the top keeps saved entries: save one you make often (maid's salary, milk) and fill it again in one tap.
Hisaab remembers the category you pick for each shop and fills it next time.

## Ask Hisaab (AI)
Tap **Ask AI** at the top of Home and type or speak a question in plain words, for example:
- "How much did I spend on fruits this month or in the last 3 months or from Feb till date?" (answers all three at once)
- "Where am I overspending in the last 3 months and how can I reduce it?"
- "Swiggy in September", "petrol this year", "top categories this month", "compare this month with last month", "what payments are due", "plan my next month", "who owes me money"
Answers are worked out instantly on your phone from your own entries, with totals, month-by-month bars and the entries behind them. Nothing is sent anywhere.
For open questions Hisaab can't work out ("Is my spending on kids reasonable?"), you can connect Claude: tap ⚙ in Ask Hisaab and paste an API key from console.anthropic.com. Each such question costs about ₹1–2 and sends a summary of your data. The key stays on that phone and is not in backups.
The **Budgets** tab shows how many categories went over budget in the last 3 months. Tap it for the reasons and what to cut.

## Savings goals
More › Savings goals (or the Goals section on Home). Add a goal with a target and a date, such as an emergency fund of ₹3 lakh by March. Hisaab shows how far you have got and how much to put aside each month to get there on time. Either tap **Add money** whenever you save towards it, or link the goal to an account (an FD, RD or separate savings account) and it follows that balance. Ask AI "How are my goals?" for a summary.

## Lend & borrow (udhaar)
Tap the people icon at the top of Home. **I gave** records money you lent or paid back; **I got** records money you borrowed or got back. Hisaab keeps a running balance per person, shows "You'll get" and "You owe" on Home, reminds you of due dates, and has **Settle up** and **Remind on WhatsApp** buttons. Your bank balance changes, but your net worth does not, because the money is still yours (or still owed).

## Credit cards and bills
- Open **More → Accounts**, edit each credit card and fill in **Statement day** and **Payment due day** (both are on your statement). Interest (3.6% a month), minimum due (5%) and late fee slabs are pre-filled; change them to match your card.
- Tap the card on Home to see the current bill, how much you have paid, what is left, the minimum, the due date and unbilled spends. Unpaid amounts carry forward to the next bill with estimated interest, late fee and 18% GST. When the next bill comes, Hisaab offers to add those charges.
- If Hisaab's figure differs from your statement, tap **Enter bill from statement**.
- **More → Bills & reminders**: add electricity, mobile, rent, insurance, school fees, SIPs and subscriptions. Mark autopay ones and Hisaab records them on the due date.
- Due and overdue items show under **Due soon** on Home. Turn on **Due-date alerts** for phone notifications, and use **Remind me in Google Calendar** on any bill or card for reminders that never miss.

## Tax report
**More → Tax report** groups the year's tax-saving payments by section (80C/123, 80D/126, NPS, home loan interest, donations, savings interest, rent), shows what is left of each limit, and compares your tax under the old and new regimes once you add your salary. Set "Counts for income tax" on any transaction to tag it yourself, add amounts paid outside Hisaab (like EPF), and download an Excel summary for your CA. In January to March, Home reminds you if 80C is not used up.

## Foreign currency
On a new transaction, tap the **₹ INR** button beside the amount and pick the currency (USD, EUR, AED and 24 more). Type the amount you paid, for example 20 for a $20 subscription. Hisaab fetches that day's exchange rate and saves the rupee value. On a credit or debit card it also adds the card's forex fee (3.5% + 18% GST by default; change it with **Edit**). You can also type your own rate, for example the one on your card statement. The list shows both the dollar amount and the rupee amount.

## EMIs: 8/12 counts
Every EMI payment shows its count, like **EMI 8/12**, in the transaction list, and **Running EMIs** on Home shows each loan's progress, what is left and the end month. For a loan EMI set up as a bill, enter **Number of payments** and **Already paid before** in the bill. The count then continues from there, and the bill stops by itself after the last payment.

## Spending alerts
If a category this month is well above your usual (the average of your last 3 months), Home shows an alert with the reason (for example "Mostly Clothing") and a suggestion to stop or cut that spending for the rest of the month. Hisaab also warns you when you save an expense that takes a category over its usual. EMIs, investments, and quarterly or yearly fees are left out. Analysis → Month shows **This month vs your usual** for every category.

## Hide balances
Tap the eye on the spending card at the top of Home, or use More → Security → **Hide balances**, to show ₹ •••• instead of your net worth and account balances.

## Quick add and shortcuts
**Quick add** on Home lists what you log often (tea, cab, groceries). Tap one to open it with the amount and category filled in.
Long-press the Hisaab icon for **Add expense, Ask Hisaab, Add income, Lend & borrow, Bills due**. Drag one onto your home screen for a one-tap button.

## Add up several entries
Press and hold any entry on Home or Transactions, then tap more entries. The bar at the bottom shows the total, for example "₹6,068 · 3 selected". Tap a date heading to select that whole day. Use the buttons to copy the total or delete the selected entries. On the Transactions tab you can also tap the tick-box button at the top to start.

## Today and the last 7 days
Home shows today's entries with today's total, then each of the last 7 days with that day's total. "Per day" is how much you spent per day this month.

## Protection against clearing data
Hisaab keeps your data inside Chrome, so clearing Chrome's **storage / site data** erases it. Clearing the **cache** is safe.
Once a day, Hisaab saves a safety copy to your **Downloads** folder (Hisaab-backup-DATE.json). If your data is ever erased, open Hisaab, tap **Restore my data** and pick the newest file. You can switch this off in More › Backup & restore. Old copies can be deleted from Downloads any time.

## Shorter Home page
Use **Customise Home** at the bottom of Home to hide sections or change their order. You can also tap any section heading (Quick add, Accounts, Running EMIs, Today and others) to fold it to one line. Hisaab remembers what you folded. Analysis and Budgets work the same way.

## Laptop: mini window and shortcuts
Open Hisaab in Chrome or Edge on your laptop (install it from the address bar for its own window). Click the small window icon at the top of Home, or press **M**, to open a **mini window that stays on top** of everything else. Type the amount, pick a category, and press **Enter**. Today's spending and the month's total update as you go. The mini window closes when you close Hisaab, so keep Hisaab open, even minimised.
Keyboard shortcuts in the main window: **N** new expense, **I** income, **T** transfer, **M** mini window.
On Windows, pin Hisaab to the taskbar and right-click it for Add expense, Add income and Bills due.

## Excel report
More → Export to Excel now opens on a **Report** page:
- your income, spending, savings and savings rate, with daily and monthly averages
- **What went well** and **Needs attention**, for example categories over budget, spending above your usual, frequent small spends like food delivery, weekend spending, card usage and late fees
- **Where you can cut back**: each category, how much it went over, how much you can save a month, and what to do
- spending by category and month-by-month income and spending, with charts
- your biggest single expenses
- **Plan for next month**: expected income, fixed payments (EMIs, bills, quarterly fees), a suggested limit for each category, what is left to save, and a daily spending limit
Sheets for categories, payees, accounts and all transactions follow.

## App lock
**More → App lock** sets a 4-digit PIN, and you can turn on **Unlock with fingerprint** there. If you forget the PIN you must erase and restore from a backup.

## Updating
Replace the files in the repository. The app picks up the new version the next time it opens online.
If you rename the repository, the app link changes; your data stays tied to the old link, so back up first and restore on the new link.

## Look
Hisaab now opens in the **Saffron** theme (charcoal with a saffron accent). Change it any time under More › Theme.
The logo is **green**. Under More › Logo colour you can pick Green, Teal, Blue, Purple, Maroon, Saffron or Charcoal for the logo inside the app and on the browser tab. The home-screen icon comes from the icon files (green); after you upload them it updates within a day or two, or remove Hisaab from the home screen and add it again.
