package com.ddinform.advers.utils.scan;

import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class QuickResponseCodeValidation {
    private static final Pattern urlPattern = Pattern.compile("(?:^|[\\W])((ht|f)tp(s?):\\/\\/|www\\.)(([\\w\\-]+\\.){1,}?([\\w\\-.~]+\\/?)*[\\p{Alnum}.,%_=?&#\\-+()\\[\\]\\*$~@!:/{};' ]*)", 42);
    private static final Pattern validUrlDomain = Pattern.compile("^www.rds2.advers.ru$");

    public boolean isURL(String str) {
        return urlPattern.matcher(str).matches();
    }

    public String replaceSpaces(String str) {
        return str.replaceAll(" ", "0%20");
    }
}
