package com.ddinform.advers.sheets;

import android.content.Context;
import com.ddinform.advers.server.socket.commands.HeaterCommands;
import com.ddinform.advers.server.socket.stages.HeaterStages;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public class HistoryEvent {
    public String command;
    public int deviceType;
    public String duration;
    public String error;
    public boolean isGrouped;
    public String stage;
    public int tempIn;
    public Date time;
    public String timeStr;
    public int voltage;

    public void setDeviceType(int i) {
        this.deviceType = i;
    }

    public boolean isAirHeater() {
        return this.deviceType == 0;
    }

    public String getDisplayCommand(Context context) {
        byte b = 4;
        String str = "";
        if (this.isGrouped) {
            if (this.stage == null) {
                return "";
            }
            String str2 = this.duration;
            if (str2 != null && !str2.isEmpty()) {
                str = " " + this.duration;
            }
            String str3 = this.stage;
            str3.hashCode();
            switch (str3.hashCode()) {
                case -664572875:
                    b = !str3.equals(HeaterStages.BLOCKING) ? (byte) -1 : (byte) 0;
                    break;
                case -466615865:
                    b = !str3.equals(HeaterStages.CIRCULATION) ? (byte) -1 : (byte) 1;
                    break;
                case 3540994:
                    b = !str3.equals("stop") ? (byte) -1 : (byte) 2;
                    break;
                case 3641717:
                    b = !str3.equals(HeaterStages.WAIT) ? (byte) -1 : (byte) 3;
                    break;
                case 3655441:
                    if (!str3.equals(HeaterStages.WORK)) {
                        b = -1;
                    }
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    return "Заблокировался" + str;
                case 1:
                    StringBuilder sb = new StringBuilder();
                    sb.append(isAirHeater() ? "Вентиляция" : "Циркуляция");
                    sb.append(str);
                    return sb.toString();
                case 2:
                    return "Останавливается" + str;
                case 3:
                    return "Ждущий режим" + str;
                case 4:
                    return "Нагрев" + str;
                default:
                    return this.stage;
            }
        }
        String str4 = this.command;
        if (str4 == null) {
            return "";
        }
        str4.hashCode();
        switch (str4.hashCode()) {
            case -1459565623:
                b = !str4.equals("ble_standby") ? (byte) -1 : (byte) 0;
                break;
            case -954398004:
                b = !str4.equals("ble_pump") ? (byte) -1 : (byte) 1;
                break;
            case -565664647:
                b = !str4.equals("ble_ventilation") ? (byte) -1 : (byte) 2;
                break;
            case -439770774:
                b = !str4.equals(HeaterCommands.START_CIRCULATION) ? (byte) -1 : (byte) 3;
                break;
            case -311884518:
                if (!str4.equals(HeaterCommands.START_HEATER)) {
                    b = -1;
                }
                break;
            case 3540994:
                b = !str4.equals("stop") ? (byte) -1 : (byte) 5;
                break;
            case 416916344:
                b = !str4.equals("ble_blowout") ? (byte) -1 : (byte) 6;
                break;
            case 1233542414:
                b = !str4.equals("ble_heating") ? (byte) -1 : (byte) 7;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return "Ждущий режим";
            case 1:
                return "Работа помпы";
            case 2:
                return isAirHeater() ? "Вентиляция" : "Циркуляция";
            case 3:
                return isAirHeater() ? "Запуск вентиляции" : "Запуск помпы";
            case 4:
                return "Запуск нагрева";
            case 5:
                if (HeaterStages.CIRCULATION.equals(this.stage)) {
                    return isAirHeater() ? "Остановка вентиляции" : "Остановка помпы";
                }
                return "Остановка";
            case 6:
                return "Продувка";
            case 7:
                return "Нагрев";
            default:
                return this.command;
        }
    }

    public String getDisplayStage(Context context) {
        if (this.isGrouped) {
            String str = this.stage;
            if (str == null) {
                return "Работа";
            }
            str.hashCode();
            switch (str) {
                case "blocking":
                    return "Изделие заблокировано";
                case "circulation":
                    return isAirHeater() ? "Работа вентиляции" : "Работа помпы";
                case "stop":
                    return "Остановка";
                case "wait":
                    return "Ждущая стадия";
                default:
                    return "Работа";
            }
        }
        String str2 = this.stage;
        if (str2 == null) {
            return "";
        }
        str2.hashCode();
        switch (str2.hashCode()) {
            case -664572875:
                if (!str2.equals(HeaterStages.BLOCKING)) {
                }
                break;
            case -466615865:
                if (!str2.equals(HeaterStages.CIRCULATION)) {
                }
                break;
            case -284840886:
                if (!str2.equals("unknown")) {
                }
                break;
            case 3540994:
                if (!str2.equals("stop")) {
                }
                break;
            case 3641717:
                if (!str2.equals(HeaterStages.WAIT)) {
                }
                break;
            case 3655441:
                if (!str2.equals(HeaterStages.WORK)) {
                }
                break;
            case 108386723:
                if (!str2.equals(HeaterStages.READY)) {
                }
                break;
            default:
                break;
        }
        /*  JADX ERROR: Method code generation error
            java.lang.NullPointerException: Switch insn not found in header
            	at java.base/java.util.Objects.requireNonNull(Unknown Source)
            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.dex.regions.Region.generate(Region.java:35)
            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
            */
        /*
            Method dump skipped, instruction units count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not com.ddinform.advers: com.ddinform.advers.sheets.HistoryEvent.getDisplayStage(android.content.Context):java.lang.String");
    }

    public String getFormattedDateTime() {
        if (this.time == null) {
            return "";
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getDefault());
            return simpleDateFormat.format(this.time);
        } catch (Exception unused) {
            return "";
        }
    }
}
