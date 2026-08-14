NurseFlow Focus — مشروع Android جاهز للبناء
============================================

اسم التطبيق: NurseFlow Focus
Package ID: com.nurseflow.focus
Version: 5.0

ما الذي تم تجهيزه؟
- ملف HTML الأصلي مضمن داخل التطبيق ويعمل بدون إنترنت للمحتوى المحلي.
- YouTube يحتاج إنترنت، ويعمل داخل WebView قدر الإمكان.
- localStorage و IndexedDB مفعّلان ليبقى تقدم الدراسة داخل التطبيق.
- استيراد ملف النسخة الاحتياطية JSON مدعوم.
- زر تصدير النسخة الاحتياطية تم ربطه بنافذة حفظ Android الأصلية.
- الروابط الخارجية تفتح في المتصفح/YouTube بدل مغادرة واجهة NurseFlow.

بناء APK في Android Studio:
1) ثبّت Android Studio الرسمي.
2) افتح هذا المجلد كمشروع Open.
3) دع Android Studio يقوم بعمل Sync وتنزيل SDK/Gradle المطلوبة.
4) من القائمة Build > Build App Bundle(s) / APK(s) > Build APK(s).
5) ملف APK التجريبي سيكون عادة في:
   app/build/outputs/apk/debug/app-debug.apk

ملاحظة: APK يعمل على Android فقط. الآيباد يحتاج PWA أو تطبيق iOS/IPA منفصل.
