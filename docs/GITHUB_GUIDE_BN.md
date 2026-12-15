# GitHub-এ আপলোড ও APK বানানোর গাইড (বাংলা)

## ধাপ ১ — GitHub-এ নতুন Repository খুলুন
1. https://github.com/new এ যান।
2. Repository name: `ThemeIconStudio`
3. **Public** বা **Private** বেছে নিন।
4. "Add a README", ".gitignore", "license" — **কিছুই টিক দেবেন না** (আমাদের ফাইলেই আছে)।
5. **Create repository** চাপুন।

## ধাপ ২ক — কম্পিউটার থেকে (Git দিয়ে, সবচেয়ে ভালো)
ZIP আনজিপ করে ফোল্ডারের ভেতরে টার্মিনাল খুলুন:

```bash
git init -b main
git add .
git commit -m "Initial commit"
git remote add origin https://github.com/<আপনার-ইউজারনেম>/ThemeIconStudio.git
git push -u origin main
```

## ধাপ ২খ — Git ছাড়া (ব্রাউজার দিয়ে)
Repository পেজে **uploading an existing file** লিংকে ক্লিক করে ফোল্ডারের **ভেতরের সব ফাইল ও ফোল্ডার** টেনে আনুন।
⚠️ `.github` ফোল্ডার লুকানো থাকতে পারে (Windows: View → Hidden items; Mac: `Cmd+Shift+.`)। এটা না গেলে APK অটো-বিল্ড হবে না।
⚠️ `gradlew` ফাইল ব্রাউজার আপলোডে executable নাও থাকতে পারে — তবে আমাদের CI নিজেই `chmod +x` করে, সমস্যা নেই।

## ধাপ ৩ — APK ডাউনলোড (অটোমেটিক)
1. Repository → **Actions** ট্যাব → **Android CI** (প্রথমবার "I understand my workflows, go ahead and enable them" চাপতে হতে পারে)।
2. রান সবুজ ✅ হলে রানটি খুলুন → নিচে **Artifacts** → `ThemeIconStudio-debug-apk` ডাউনলোড।
3. ZIP থেকে `app-debug.apk` বের করে ফোনে ইনস্টল করুন (ফোনে "Unknown sources" অনুমতি দিতে হবে)।

লাল ❌ হলে লগের ফেল হওয়া ধাপ খুলে ত্রুটির লেখা কপি করে আমাকে পাঠান।

## ধাপ ৪ — Releases পেজে APK (ঐচ্ছিক)
```bash
git tag v0.1.0
git push origin v0.1.0
```
কিছুক্ষণ পর **Releases** সেকশনে `ThemeIconStudio-v0.1.0.apk` পাবেন।

## Android Studio-তে খুলতে
Android Studio → **Open** → ফোল্ডার বেছে নিন → Gradle sync শেষ হলে ▶ Run।
(JDK 17 ও Android SDK 35 লাগবে; Studio সাধারণত নিজেই ইনস্টল করতে বলে।)

## Play Store-এর জন্য
দেখুন [RELEASE.md](RELEASE.md)।

## নিরাপত্তা সতর্কতা
`.jks`/`.keystore`, API key, পাসওয়ার্ড **কখনো** GitHub-এ আপলোড করবেন না। `.gitignore` এগুলো আটকায়, তবুও সতর্ক থাকুন।
