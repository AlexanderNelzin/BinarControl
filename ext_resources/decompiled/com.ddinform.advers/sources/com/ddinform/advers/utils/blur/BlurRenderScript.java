package com.ddinform.advers.utils.blur;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;

/* JADX INFO: loaded from: classes.dex */
public class BlurRenderScript {
    private ScriptIntrinsicBlur blurScript;
    private RenderScript rs;

    public Bitmap blurBitmap(Context context, Bitmap bitmap, float f) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap);
        if (this.rs == null || this.blurScript == null) {
            RenderScript renderScriptCreate = RenderScript.create(context);
            this.rs = renderScriptCreate;
            this.blurScript = ScriptIntrinsicBlur.create(renderScriptCreate, Element.U8_4(renderScriptCreate));
        }
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.rs, bitmap);
        Allocation allocationCreateFromBitmap2 = Allocation.createFromBitmap(this.rs, bitmapCreateBitmap);
        this.blurScript.setRadius(f);
        this.blurScript.setInput(allocationCreateFromBitmap);
        this.blurScript.forEach(allocationCreateFromBitmap2);
        allocationCreateFromBitmap2.copyTo(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }
}
