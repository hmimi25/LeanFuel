LeanFuel - الدفعة 2
1) ارفع كل ملفات الزيب إلى GitHub (Add file > Upload files > Commit changes). ثم افتح config.js واملأ API_KEY (و WA_NUMBER إن أردت).
2) تحديث Firebase (مرة واحدة):
   أ. Realtime Database > Rules: امسح الموجود والصق محتوى firebase-rules.json ثم Publish.
   ب. Build > Authentication > Get started > Sign-in method > Email/Password > Enable.
   ج. تبويب Users > Add user: البريد admin@leanfuel.app وكلمة السر = كود لوحة التحكم الخاص بك (8 رموز فأكثر).
   د. Project settings (الترس) > General > Web API Key: انسخه وضعه في config.js مكان PUT_WEB_API_KEY_HERE.
3) لوحة التحكم: https://اسمك.github.io/اسم-المستودع/admin.html
لا ترفع codes-list.txt ولا codes-import.json ولا firebase-rules.json إلى GitHub.
