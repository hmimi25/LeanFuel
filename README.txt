LeanFuel - خطوات التشغيل (مرة واحدة فقط)

أ) ربط الأكواد بقاعدة بيانات مجانية (Firebase) لتعمل كل كود مرة واحدة:
1) ادخل console.firebase.google.com بحساب جوجل > Create project (أي اسم، عطّل Analytics).
2) من القائمة: Build > Realtime Database > Create Database > اختر Start in locked mode.
3) تبويب Rules: امسح المحتوى والصق محتوى ملف firebase-rules.json ثم Publish.
4) تبويب Data: النقاط الثلاث (⋮) > Import JSON > اختر ملف codes-import.json (ملف المشرف).
5) انسخ رابط قاعدة البيانات الظاهر أعلى تبويب Data (يشبه https://xxxx-default-rtdb.firebaseio.com).
6) افتح config.js وضع الرابط مكان PUT_YOUR_URL_HERE (بين علامتي الاقتباس، دون / في النهاية).

ب) النشر على GitHub Pages:
1) مستودع جديد Public > Add file > Upload files: ارفع كل ملفات الزيب (7 ملفات).
2) Settings > Pages > Deploy from a branch > main / root > Save.
3) الرابط: https://اسمك.github.io/اسم-المستودع/

إدارة الأكواد من Firebase > Data > codes:
- لإلغاء كود: أضف تحته revoked = true (أو احذفه).
- لتحرير كود علقت على جهاز: احذف العقدة claim تحت الكود.
- لا ترفع codes-import.json ولا codes-list.txt إلى GitHub.
