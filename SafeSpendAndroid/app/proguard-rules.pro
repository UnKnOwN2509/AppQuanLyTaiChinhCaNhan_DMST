# Keep rules for Luong Ngay MVP release builds (CH2021)
-keep class com.dmst.luongngay.model.** { *; }
-keepclassmembers enum com.dmst.luongngay.model.** {
    public static **[] values();
    public static ** valueOf(java.lang.String);
}
