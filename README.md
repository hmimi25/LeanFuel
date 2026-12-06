<div align="center">

<img src="icon-512.png" width="130" alt="LeanFuel">

# LeanFuel – وقود العضلات

**احسب سعراتك، واحصل على وجبات جزائرية بسيطة ومحسوبة، واحتفظ بعضلاتك بلا دهون.**

![PWA](https://img.shields.io/badge/PWA-قابل_للتثبيت-0e5a46?style=for-the-badge)
![Arabic](https://img.shields.io/badge/RTL-واجهة_عربية-e8b84a?style=for-the-badge&labelColor=04221c)
![Firebase](https://img.shields.io/badge/Firebase-أكواد_الاشتراك-a8601f?style=for-the-badge)
![Offline](https://img.shields.io/badge/يعمل-بعد_التحميل-0b3d31?style=for-the-badge)

<br>

<img src="preview-1.jpg" width="230" alt="شاشة التفعيل">
&nbsp;
<img src="preview-2.jpg" width="230" alt="الحاسبة والنتيجة">
&nbsp;
<img src="preview-3.jpg" width="230" alt="خطة الوجبات">

</div>

<div dir="rtl">

## نبذة

**LeanFuel** تطبيق ويب تقدّمي (PWA) يعمل على الهاتف كأنه تطبيق أصلي. يحسب احتياجك اليومي من السعرات والمغذيات حسب جسمك وهدفك، ثم يبني لك **خطة 7 أيام** من أطعمة متوفرة في السوق الجزائري وبأسعار في المتناول، مع الحفاظ على الكتلة العضلية وتقليل الدهون.

## المميزات

- **حاسبة علمية:** تعتمد معادلات منشورة (Mifflin-St Jeor، وKatch-McArdle عند إدخال نسبة الدهون).
- **3 أهداف:** تنشيف (عجز 15%)، تثبيت، بناء نظيف (فائض 10%).
- **خطة وجبات لـ 7 أيام:** من 3 إلى 5 وجبات يوميًا، بكميات بالغرام تطابق هدفك، وتتنوع من يوم لآخر.
- **30 طعامًا جزائريًا بسيطًا:** دجاج، سردين، بيض، عدس، حمص، كسكس، خبز، تمر وغيرها، لكل منها أيقونة بصورة.
- **تتبّع اليوم:** المس الطعام عند تناوله ليمتلئ شريط السعرات المتناولة.
- **ملف PDF من صفحة واحدة:** كل البرنامج في صفحة A4 أفقية جاهزة للطباعة والمشاركة، ويعمل على iPhone وAndroid.
- **زر «غيّر الوجبات»:** يبدّل الأطعمة مع بقاء الأهداف نفسها.
- **واجهة فاخرة:** زجاجية داكنة بألوان الزمرد والذهب، وفيديو خلفية، وصور تنساب أسفل الشاشة الأولى، وأنيميشن ناعم.
- **قابل للتثبيت:** يُضاف إلى الشاشة الرئيسية، ويحفظ بياناتك على جهازك.

## كيف تُحسب الأرقام

| البند | الطريقة |
|---|---|
| معدل الأيض الأساسي | Mifflin-St Jeor، أو Katch-McArdle إن عُرفت نسبة الدهون |
| الاحتياج الكلي | الأيض الأساسي × معامل النشاط (1.2 إلى 1.9) |
| السعرات المستهدفة | تنشيف −15%، تثبيت 0%، بناء نظيف +10% (دون أن تقل عن الأيض الأساسي) |
| البروتين | بين 1.8 و2.6 غ لكل كغ حسب الهدف |
| الدهون | 27% من السعرات على الأقل (وبحد أدنى 0.7 غ/كغ) |
| الكربوهيدرات | المتبقي من السعرات |
| الألياف والماء | 14 غ لكل 1000 سعرة، و≈ 35 مل لكل كغ |

## نظام الاشتراك

التطبيق لا يعمل إلا بكود تفعيل:

- كل كود **يعمل مرة واحدة وعلى جهاز واحد فقط**، ثم يبقى مرتبطًا بصاحبه.
- مدد الاشتراك: **شهر، 3 أشهر، سنة، دائم**.
- تُحسب المدة من لحظة التفعيل على خادم Firebase.
- اشتراك الشهر يتيح **حسابًا واحدًا كل 30 يومًا**، واشتراك 3 أشهر **حسابين**، والسنوي والدائم **غير محدودين**.
- يمكن للمشرف إلغاء أي كود في أي وقت.

## التقنيات

- HTML وCSS وJavaScript خالصة، بلا إطار عمل ولا خطوات بناء.
- Service Worker وWeb App Manifest للتثبيت والعمل بعد التحميل.
- Firebase Realtime Database (الخطة المجانية) لحفظ الأكواد عبر واجهة REST.
- Canvas لرسم التقرير، ومولّد PDF مدمج بلا مكتبات خارجية.
- خطوط Google: Changa وLalezar.

## محتوى المستودع

كل الملفات في مجلد واحد بلا مجلدات فرعية:

| الملف | الوظيفة |
|---|---|
| `index.html` | التطبيق كله (الواجهة والمنطق) |
| `config.js` | رابط قاعدة بيانات Firebase |
| `sw.js` · `manifest.webmanifest` | التثبيت والعمل بعد التحميل |
| `icon-192.png` · `icon-512.png` | أيقونات التطبيق |
| `bg.mp4` · `bgb.mp4` · `bg.jpg` | فيديو الخلفية (واضح وضبابي) وصورته الثابتة |
| `s1.jpg` … `s6.jpg` | الصور المتحركة أسفل الشاشة الأولى |
| `f-*.jpg` | أيقونات الأطعمة الثلاثون |
| `preview-*.jpg` | لقطات العرض في هذا الملف |

## النشر على GitHub Pages

1. ارفع كل الملفات إلى مستودع **Public**.
2. **Settings ← Pages ← Branch: `main` / root ← Save**.
3. افتح الرابط: `https://USERNAME.github.io/REPO/`.
4. من المتصفح اختر **إضافة إلى الشاشة الرئيسية**، أو اضغط زر «تثبيت التطبيق» داخل التطبيق.

## ربط Firebase (للمشرف)

1. أنشئ مشروعًا على [Firebase Console](https://console.firebase.google.com) وفعّل **Realtime Database** في وضع locked.
2. في تبويب **Rules** الصق قواعد تسمح بقراءة كود واحد وتسجيل `claim` مرة واحدة فقط، ثم **Publish**.
3. في تبويب **Data** استورد ملف الأكواد بصيغة JSON على الشكل `codes/{CODE}/dur` (المدة بالأيام، و`0` للدائم).
4. ضع رابط القاعدة في `config.js`:

```js
const DB_URL = "https://YOUR-PROJECT-default-rtdb.REGION.firebasedatabase.app";
```

لإلغاء كود أضف تحته `revoked: true`، ولتحرير كود علق على جهاز احذف العقدة `claim` تحته.

> لا ترفع ملفات الأكواد إلى المستودع أبدًا.

## إخلاء مسؤولية

المعلومات في التطبيق للتثقيف العام وليست بديلًا عن الاستشارة الطبية. استشر طبيبًا إن كنت مريضًا أو حاملًا أو تحت 18 سنة. القيم الغذائية تقريبية.

## المصادر العلمية

- Mifflin MD et al., *Am J Clin Nutr*, 1990.
- Jäger R et al., *ISSN Position Stand: Protein and Exercise*, 2017.
- Morton RW et al., *Br J Sports Med*, 2018.
- Helms ER et al., *J Int Soc Sports Nutr*, 2014.
- Garthe I et al., *Int J Sport Nutr Exerc Metab*, 2011.
- IOM/NASEM – الألياف والماء.
- USDA FoodData Central – القيم الغذائية.

</div>

---

## English summary

**LeanFuel** is an Arabic-first (RTL) installable PWA that calculates daily calories and macros (Mifflin-St Jeor / Katch-McArdle) and builds a varied 7-day meal plan from simple, affordable Algerian foods, aimed at keeping lean muscle mass. Access is gated by single-use activation codes stored in Firebase Realtime Database (1-month, 3-month, 1-year and lifetime plans). It exports a one-page A4 PDF of the full program and works on iOS and Android. Pure HTML/CSS/JS, no build step, hosted on GitHub Pages.

© LeanFuel. All rights reserved.
