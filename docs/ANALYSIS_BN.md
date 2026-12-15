# প্রজেক্ট বিশ্লেষণ (Theme — Icon Design Studio)

## এটা কী?
Kotlin + Jetpack Compose (Material 3) দিয়ে বানানো একটি **Android স্টার্টার অ্যাপ**। অ্যাপ আইকন ডিজাইন করার একটি স্টুডিওর প্রাথমিক কাঠামো (UI প্রোটোটাইপ)।

| বিষয় | মান |
|---|---|
| Package / applicationId | `com.theme.iconstudio` |
| Kotlin / AGP | 2.0.21 / 8.7.3 |
| Compose BOM | 2024.12.01 |
| minSdk / targetSdk / compileSdk | 23 / 35 / 35 |
| সোর্স ফাইল | মাত্র ১টি Kotlin ফাইল (`MainActivity.kt`, ~230 লাইন) |

## আছে যা
- ৪টি ট্যাব: Home, Studio, Packs, Saved (bottom navigation)
- Studio: ৬টি স্টাইল প্রিসেট (Glass, Gradient, Neon, Minimal, 3D, Metallic), Rounded/Circle শেপ, লাইভ গ্রেডিয়েন্ট প্রিভিউ, নাম ইনপুট
- Packs: ২ কলামের গ্রিড
- "Save design" বাটন ও AI Generator কার্ড — **এখনো কাজ করে না** (placeholder)

## ZIP-এ যা ছিল না (GitHub-এ ব্যবহারের জন্য সমস্যা)
| # | সমস্যা | সমাধান (এই প্যাকেজে করা হয়েছে) |
|---|---|---|
| 1 | `gradlew` / `gradle-wrapper.jar` ছিল না → GitHub বা অন্য কেউ সরাসরি বিল্ড করতে পারত না | Gradle 8.10.2 wrapper যোগ |
| 2 | `.gitignore` ছিল না → `build/`, `.idea/`, `local.properties` গিটে চলে যেত | `.gitignore`, `.gitattributes`, `.editorconfig` |
| 3 | CI ছিল না | GitHub Actions: প্রতি push-এ APK বিল্ড + lint; tag দিলে Release-এ APK |
| 4 | অ্যাপ আইকন ছিল না (ডিফল্ট রোবট আইকন আসত) | আপনার দেওয়া "Theme" লোগো আইকন (Adaptive + সব ডেনসিটির PNG + round) |
| 5 | অ্যাপের নাম ম্যানিফেস্টে হার্ডকোড | `strings.xml`-এ সরানো |
| 6 | Java/Kotlin target নির্দিষ্ট ছিল না; release-এ R8 বন্ধ | Java 17, R8 + resource shrinking, `proguard-rules.pro` |
| 7 | অব্যবহৃত dependency (navigation, viewmodel) | কমেন্ট করে রাখা হয়েছে; দরকারে চালু করুন |
| 8 | LICENSE, CONTRIBUTING, Issue/PR template, Dependabot ছিল না | সব যোগ করা হয়েছে |

> কোডের লজিক (`MainActivity.kt`) **অপরিবর্তিত** রাখা হয়েছে, যাতে আপনার ডিজাইন নষ্ট না হয়।

## কোডে পর্যবেক্ষণ (পরের ধাপের জন্য)
1. **সব UI একটি ফাইলে** — বড় হলে `ui/home`, `ui/studio`, `ui/packs`, `ui/theme` ফাইলে ভাগ করুন।
2. **নেভিগেশন** `String` ট্যাব দিয়ে হচ্ছে; `navigation-compose` চালু করে `NavHost` ব্যবহার করুন (ব্যাক-বাটন ও state সংরক্ষণ ভালো হবে)।
3. **State** (`title`, `shape`, `selectedStyle`) `remember`-এ আছে — screen rotate করলে/প্রসেস মরলে হারাবে। `rememberSaveable` বা `ViewModel` ব্যবহার করুন।
4. **Studio স্ক্রিন স্ক্রল হয় না** — ছোট ফোনে বা বড় ফন্টে কন্টেন্ট কেটে যেতে পারে; `verticalScroll` বা `LazyColumn` দিন।
5. **রঙ হার্ডকোড** — `MaterialTheme` (`ui/theme/Theme.kt`) এ রঙ/টাইপোগ্রাফি কেন্দ্রীভূত করুন, dark mode সহজ হবে।
6. **UI টেক্সট হার্ডকোড** — বাংলা সহ ভাষা যোগ করতে `strings.xml` ব্যবহার করুন।
7. **টেস্ট নেই** — অন্তত একটি Compose UI test ও ViewModel unit test যোগ করুন।
8. **AI ফিচার**: API key কখনো অ্যাপে বা GitHub-এ রাখবেন না; নিজস্ব backend দিয়ে কল করুন।

## সীমাবদ্ধতা
এই পরিবেশে Android SDK/Maven নেটওয়ার্ক বন্ধ ছিল, তাই এখানে অ্যাপটি **কম্পাইল করে পরীক্ষা করা যায়নি**। বিল্ড কনফিগ মূল zip-এর ভার্সনগুলোই ধরে (যেগুলো পরস্পর সামঞ্জস্যপূর্ণ) তৈরি। GitHub Actions-এ প্রথম রান-ই আসল পরীক্ষা; ফেল করলে লগ আমাকে পাঠান, ঠিক করে দেব।
