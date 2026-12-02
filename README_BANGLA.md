# HASIB-GLORY-BOT — Standalone Android project

এটি remote-controller নয়। Python source APK-এর ভেতরে Chaquopy দিয়ে bundle করার project।
Dashboard ফোনের ভিতরে `http://127.0.0.1:20000/`-এ চলবে; আলাদা public hosting লাগবে না।

## APK তৈরি
1. ZIP extract করে GitHub-এ একটি repository-তে সব ফাইল upload করুন।
2. GitHub → Actions → `Build HASIB Glory APK` → Run workflow চাপুন।
3. Build সফল হলে Artifacts থেকে `HASIB-GLORY-BOT-debug-apk` download করুন।
4. ZIP extract করে `app-debug.apk` ফোনে install করুন।

GitHub Actions শুধু APK compile করে; bot GitHub/VPS-এ চলবে না—ইনস্টল করা ফোনেই চলবে।

## গুরুত্বপূর্ণ
- এটি প্রথম Android build scaffold, tested APK নয়। `aiohttp`, `pycryptodome`, `httpx` ইত্যাদি package Android/Chaquopy-তে build/runtime compatible কি না CI-তে যাচাই হবে।
- Build fail হলে Actions-এর লাল error/log পাঠাবেন; সেটি অনুযায়ী dependency বা Android code ঠিক করতে হবে।
- ZIP-এ আপনার পুরনো accounts/tokens/device credentials রাখা হয়নি। নিরাপত্তার জন্য ফাঁকা `accounts.json` রাখা হয়েছে।
- START BOT ENGINE চাপলে foreground notification আসবে; notification-এর STOP action app process বন্ধ করে Python engine থামায়।
- Android battery optimization থেকে app-কে unrestricted/Don't optimize করতে হতে পারে।
- প্রথম build-এ arm64-v8a ও Python 3.11 target করা হয়েছে। Floating overlay এবং account-file import UI এই প্রাথমিক build-এ নেই।
