package com.ddinform.advers.activities.update.ble;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcelable;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.view.ViewCompat;
import androidx.profileinstaller.ProfileVerifier;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.timers.DragonflyTimersSender;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.utils.domain.Intents;
import com.ddinform.advers.utils.extensions.StatusBarUtils;
import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CheckUpdateActivity extends AppCompatActivity {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.activities.update.ble.CheckUpdateActivity";
    private static final String DESCRIPTION = "description";
    private static final String ICON = "icon";
    private static final String[] PERMISSIONS_STORAGE = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    private static final int REQUEST_EXTERNAL_STORAGE = 1;
    private static final String TAG = "CheckUpdateActivity";
    private static final String TIME = "time";
    private static final String TITLE = "catname";
    public static boolean isAction;
    private int High_Addr;
    int[] IMAGES;
    final int[] IMAGES_1;
    final int[] IMAGES_2;
    private byte[] PicMemory;
    SimpleAdapter adapterListPanel;
    BroadcastReceiver br;
    BroadcastReceiver broad_rec;
    int crcMain;
    private byte[] dataMemory;
    int deviceType;
    private int endAddr;
    int filePostionSelected;
    private byte[] imageMemory;
    public int isClearMemoryMain;
    public boolean isCrcOk;
    public boolean isDownloadFalse;
    public boolean isPacketOk;
    public int lastPacket;
    Timer mTimer;
    Timer modemTimer;
    public int needAddress;
    Palitra[] palitra;
    int pointOnServer;
    int posUpdateProgress;
    int positionListFirmwares;
    Resources res;
    SeekBar seek_updateInfo;
    String serverData;
    int serverLine;
    String serverName;
    int serverQuantity;
    int serverResult;
    public byte shortCrc;
    int stateModem;
    int test_count;
    TextView text_updateInfo;
    TextView text_updateInfo1;
    TextView text_updateInfo2;
    TextView text_updateInfo3;
    long timePacketRead;
    long timePacketSend;
    int typeDevice;
    int typeFirmwareDevice;
    int updateProgress;
    Uri uriFile;
    String versionBootloader;
    int versionBootloaderA;
    int versionBootloaderB;
    String versionHeater;
    String versionModem;
    String versionPanel;
    public int[] bitmap = new int[15];
    int SERVER_MAX = 100;
    int pointOnServerMax = 1000;
    private int startAddr = -1;
    ArrayList<String> listFirmwarePanel = new ArrayList<>();
    private final ArrayList<HashMap<String, Object>> arrayListPanel = new ArrayList<>();
    private final ArrayList<HashMap<String, Object>> arrayListHeater = new ArrayList<>();
    int[] version = {0, 0, 0, 0};
    ArrayList<ListFirmwares> listFirmwares = new ArrayList<>();
    final int[] IMAGES_50 = {R.raw.ch_im_0, R.raw.ch_im_1, R.raw.ch_im_2, R.raw.ch_im_3, R.raw.ch_im_4, R.raw.ch_im_5, R.raw.ch_im_6, R.raw.ch_im_7, R.raw.ch_im_8, R.raw.ch_im_9, R.raw.ch_im_10, R.raw.ch_im_11, R.raw.ch_im_12, R.raw.ch_im_13, R.raw.ch_im_14, R.raw.ch_im_15, R.raw.ch_im_16, R.raw.ch_im_17, R.raw.ch_im_18, R.raw.ch_im_19, R.raw.ch_im_20, R.raw.ch_im_21, R.raw.ch_im_22, R.raw.ch_im_23, R.raw.ch_im_24, R.raw.ch_im_25, R.raw.ch_im_26, R.raw.ch_im_27, R.raw.ch_im_28, R.raw.ch_im_29, R.raw.ch_im_30, R.raw.ch_im_31, R.raw.ch_im_32, R.raw.ch_im_33, R.raw.ch_im_34, R.raw.ch_im_35, R.raw.ch_im_36, R.raw.ch_im_37, R.raw.ch_im_38, R.raw.ch_im_39, R.raw.ch_im_40, R.raw.ch_im_41, R.raw.ch_im_42, R.raw.ch_im_43, R.raw.ch_im_44, R.raw.ch_im_45, R.raw.ch_im_46, R.raw.ch_im_47, R.raw.ch_im_48, R.raw.ch_im_49, R.raw.ch_im_50, R.raw.ch_im_51, R.raw.ch_im_52, R.raw.ch_im_53, R.raw.ch_im_54, R.raw.ch_im_55, R.raw.ch_im_56, R.raw.ch_im_57, R.raw.ch_im_58, R.raw.ch_im_59, R.raw.ch_im_60, R.raw.ch_im_61, R.raw.ch_im_62, R.raw.ch_im_63, R.raw.ch_im_64, R.raw.ch_im_65, R.raw.ch_im_66, R.raw.ch_im_67, R.raw.ch_im_68, R.raw.ch_im_69, R.raw.ch_im_70, R.raw.ch_im_71, R.raw.ch_im_72, R.raw.ch_im_73, R.raw.ch_im_74, R.raw.ch_im_75, R.raw.ch_im_76, R.raw.ch_im_77, R.raw.ch_im_78, R.raw.ch_im_79, R.raw.ch_im_80, R.raw.ch_im_81, R.raw.ch_im_82, R.raw.ch_im_83, R.raw.ch_im_84, R.raw.ch_im_85, R.raw.ch_im_86, R.raw.ch_im_87, R.raw.ch_im_88, R.raw.ch_im_89, R.raw.ch_im_90, R.raw.ch_im_91, R.raw.ch_im_92, R.raw.ch_im_93, R.raw.ch_im_94, R.raw.ch_im_95, R.raw.ch_im_96, R.raw.ch_im_97, R.raw.ch_im_98, R.raw.ch_im_99, R.raw.ch_im_100, R.raw.ch_im_101, R.raw.ch_im_102, R.raw.ch_im_103, R.raw.ch_im_104, R.raw.ch_im_105, R.raw.ch_im_106, R.raw.ch_im_107, R.raw.ch_im_108, R.raw.ch_im_109, R.raw.ch_im_110, R.raw.ch_im_111, R.raw.ch_im_112, R.raw.ch_im_113, R.raw.ch_im_114, R.raw.ch_im_115, R.raw.ch_im_116, R.raw.ch_im_117, R.raw.ch_im_118, R.raw.ch_im_119, R.raw.ch_im_120, R.raw.ch_im_121, R.raw.ch_im_122, R.raw.ch_im_123, R.raw.ch_im_124, R.raw.ch_im_125, R.raw.ch_im_126, R.raw.ch_im_127, R.raw.ch_im_128, R.raw.ch_im_129, R.raw.ch_im_130, R.raw.ch_im_131, R.raw.ch_im_132, R.raw.ch_im_133, R.raw.ch_im_134, R.raw.ch_im_135, R.raw.ch_im_136, R.raw.ch_im_137, R.raw.ch_im_138};
    final int[] IMAGES_MAZ = {R.raw.maz_im_0, R.raw.maz_im_1, R.raw.maz_im_2, R.raw.maz_im_3, R.raw.maz_im_4, R.raw.maz_im_5, R.raw.maz_im_6, R.raw.maz_im_7, R.raw.maz_im_8, R.raw.maz_im_9, R.raw.maz_im_10, R.raw.maz_im_11, R.raw.maz_im_12, R.raw.maz_im_13, R.raw.maz_im_14, R.raw.maz_im_15, R.raw.maz_im_16, R.raw.maz_im_17, R.raw.maz_im_18, R.raw.maz_im_19, R.raw.maz_im_20, R.raw.maz_im_21, R.raw.maz_im_22, R.raw.maz_im_23, R.raw.maz_im_24, R.raw.maz_im_25, R.raw.maz_im_26, R.raw.maz_im_27, R.raw.maz_im_28, R.raw.maz_im_29, R.raw.maz_im_30, R.raw.maz_im_31, R.raw.maz_im_32, R.raw.maz_im_33, R.raw.maz_im_34, R.raw.maz_im_35, R.raw.maz_im_36, R.raw.maz_im_37, R.raw.maz_im_38, R.raw.maz_im_39, R.raw.maz_im_40, R.raw.maz_im_41, R.raw.maz_im_42, R.raw.maz_im_43, R.raw.maz_im_44, R.raw.maz_im_45, R.raw.maz_im_46, R.raw.maz_im_47, R.raw.maz_im_48, R.raw.maz_im_49, R.raw.maz_im_50, R.raw.maz_im_51, R.raw.maz_im_52, R.raw.maz_im_53, R.raw.maz_im_54, R.raw.maz_im_55, R.raw.maz_im_56, R.raw.maz_im_57, R.raw.maz_im_58, R.raw.maz_im_59, R.raw.maz_im_60, R.raw.maz_im_61, R.raw.maz_im_62, R.raw.maz_im_63, R.raw.maz_im_64, R.raw.maz_im_65, R.raw.maz_im_66, R.raw.maz_im_67, R.raw.maz_im_68, R.raw.maz_im_69, R.raw.maz_im_70, R.raw.maz_im_71, R.raw.maz_im_72, R.raw.maz_im_73, R.raw.maz_im_74, R.raw.maz_im_75, R.raw.maz_im_76, R.raw.maz_im_77, R.raw.maz_im_78, R.raw.maz_im_79, R.raw.maz_im_80, R.raw.maz_im_81, R.raw.maz_im_82, R.raw.maz_im_83, R.raw.maz_im_84, R.raw.maz_im_85, R.raw.maz_im_86, R.raw.maz_im_87, R.raw.maz_im_88, R.raw.maz_im_89, R.raw.maz_im_90, R.raw.maz_im_91, R.raw.maz_im_92, R.raw.maz_im_93, R.raw.maz_im_94, R.raw.maz_im_95, R.raw.maz_im_96, R.raw.maz_im_97, R.raw.maz_im_98, R.raw.maz_im_99, R.raw.maz_im_100, R.raw.maz_im_101, R.raw.maz_im_102, R.raw.maz_im_103, R.raw.maz_im_104, R.raw.maz_im_105, R.raw.maz_im_106, R.raw.maz_im_107, R.raw.maz_im_108, R.raw.maz_im_109, R.raw.maz_im_110, R.raw.maz_im_111, R.raw.maz_im_112, R.raw.maz_im_113, R.raw.maz_im_114, R.raw.maz_im_115, R.raw.maz_im_116, R.raw.maz_im_117, R.raw.maz_im_118, R.raw.maz_im_119, R.raw.maz_im_120, R.raw.maz_im_121, R.raw.maz_im_122, R.raw.maz_im_123, R.raw.maz_im_124, R.raw.maz_im_125, R.raw.maz_im_126, R.raw.maz_im_127, R.raw.maz_im_128, R.raw.maz_im_129, R.raw.gz_im_120, R.raw.maz_im_130};
    final int[] IMAGES_4 = {R.raw.bt_im_0, R.raw.bt_im_1, R.raw.bt_im_2, R.raw.bt_im_3, R.raw.bt_im_4, R.raw.bt_im_5, R.raw.bt_im_6, R.raw.bt_im_7, R.raw.bt_im_8, R.raw.bt_im_9, R.raw.bt_im_10, R.raw.bt_im_11, R.raw.bt_im_12, R.raw.bt_im_13, R.raw.bt_im_14, R.raw.bt_im_15, R.raw.bt_im_16, R.raw.bt_im_17, R.raw.bt_im_18, R.raw.bt_im_19, R.raw.bt_im_20, R.raw.bt_im_21, R.raw.bt_im_22, R.raw.bt_im_23, R.raw.bt_im_24, R.raw.bt_im_25, R.raw.bt_im_26, R.raw.bt_im_27, R.raw.bt_im_28, R.raw.bt_im_29, R.raw.bt_im_30, R.raw.bt_im_31, R.raw.bt_im_32, R.raw.bt_im_33, R.raw.bt_im_34, R.raw.bt_im_35, R.raw.bt_im_36, R.raw.bt_im_37, R.raw.bt_im_38, R.raw.bt_im_39, R.raw.bt_im_40, R.raw.bt_im_41, R.raw.bt_im_42, R.raw.bt_im_43, R.raw.bt_im_44, R.raw.bt_im_45, R.raw.bt_im_46, R.raw.bt_im_47, R.raw.bt_im_48, R.raw.bt_im_49, R.raw.bt_im_50, R.raw.bt_im_51, R.raw.bt_im_52, R.raw.bt_im_53, R.raw.bt_im_54, R.raw.bt_im_55, R.raw.bt_im_56, R.raw.bt_im_57, R.raw.bt_im_58, R.raw.gz_im_59, R.raw.bt_im_60, R.raw.bt_im_61, R.raw.bt_im_62, R.raw.bt_im_63, R.raw.bt_im_64, R.raw.bt_im_65, R.raw.bt_im_66, R.raw.bt_im_67, R.raw.bt_im_68, R.raw.bt_im_69, R.raw.bt_im_70, R.raw.bt_im_71, R.raw.bt_im_72, R.raw.bt_im_73, R.raw.bt_im_74, R.raw.bt_im_75, R.raw.bt_im_76, R.raw.bt_im_77, R.raw.bt_im_78, R.raw.bt_im_79, R.raw.bt_im_80, R.raw.bt_im_81, R.raw.bt_im_82, R.raw.bt_im_83, R.raw.bt_im_84, R.raw.bt_im_85, R.raw.bt_im_86, R.raw.bt_im_87, R.raw.bt_im_88, R.raw.bt_im_89, R.raw.bt_im_90, R.raw.bt_im_91, R.raw.bt_im_92, R.raw.bt_im_93, R.raw.bt_im_94, R.raw.bt_im_95, R.raw.bt_im_96, R.raw.bt_im_97, R.raw.bt_im_98, R.raw.bt_im_99, R.raw.bt_im_100, R.raw.bt_im_101, R.raw.bt_im_102, R.raw.bt_im_103, R.raw.bt_im_104, R.raw.bt_im_105, R.raw.bt_im_106, R.raw.bt_im_107, R.raw.bt_im_108, R.raw.bt_im_109, R.raw.bt_im_110, R.raw.bt_im_111, R.raw.bt_im_112, R.raw.bt_im_113, R.raw.bt_im_114, R.raw.bt_im_115, R.raw.bt_im_116, R.raw.bt_im_117, R.raw.bt_im_118, R.raw.bt_im_119, R.raw.kr_im_120, R.raw.kr_im_121, R.raw.kr_im_122, R.raw.kr_im_123, R.raw.kr_im_124, R.raw.kr_im_125, R.raw.kr_im_126, R.raw.kr_im_127, R.raw.kr_im_128, R.raw.kr_im_129, R.raw.gz_im_120, R.raw.gz_im_121, R.raw.gz_im_122, R.raw.bt_im_120};
    final int[] IMAGES_3 = {R.raw.bt_im_0, R.raw.bt_im_1, R.raw.bt_im_2, R.raw.bt_im_3, R.raw.bt_im_4, R.raw.bt_im_5, R.raw.bt_im_6, R.raw.bt_im_7, R.raw.bt_im_8, R.raw.bt_im_9, R.raw.bt_im_10, R.raw.bt_im_11, R.raw.bt_im_12, R.raw.bt_im_13, R.raw.bt_im_14, R.raw.bt_im_15, R.raw.bt_im_16, R.raw.bt_im_17, R.raw.bt_im_18, R.raw.bt_im_19, R.raw.bt_im_20, R.raw.bt_im_21, R.raw.bt_im_22, R.raw.bt_im_23, R.raw.bt_im_24, R.raw.bt_im_25, R.raw.bt_im_26, R.raw.bt_im_27, R.raw.bt_im_28, R.raw.bt_im_29, R.raw.bt_im_30, R.raw.bt_im_31, R.raw.bt_im_32, R.raw.bt_im_33, R.raw.bt_im_34, R.raw.bt_im_35, R.raw.bt_im_36, R.raw.bt_im_37, R.raw.bt_im_38, R.raw.bt_im_39, R.raw.bt_im_40, R.raw.bt_im_41, R.raw.bt_im_42, R.raw.bt_im_43, R.raw.bt_im_44, R.raw.bt_im_45, R.raw.bt_im_46, R.raw.bt_im_47, R.raw.bt_im_48, R.raw.bt_im_49, R.raw.bt_im_50, R.raw.bt_im_51, R.raw.bt_im_52, R.raw.bt_im_53, R.raw.bt_im_54, R.raw.bt_im_55, R.raw.bt_im_56, R.raw.bt_im_57, R.raw.bt_im_58, R.raw.gz_im_59, R.raw.bt_im_60, R.raw.bt_im_61, R.raw.bt_im_62, R.raw.bt_im_63, R.raw.bt_im_64, R.raw.bt_im_65, R.raw.bt_im_66, R.raw.bt_im_67, R.raw.bt_im_68, R.raw.bt_im_69, R.raw.bt_im_70, R.raw.bt_im_71, R.raw.bt_im_72, R.raw.bt_im_73, R.raw.bt_im_74, R.raw.bt_im_75, R.raw.bt_im_76, R.raw.bt_im_77, R.raw.bt_im_78, R.raw.bt_im_79, R.raw.bt_im_80, R.raw.bt_im_81, R.raw.bt_im_82, R.raw.bt_im_83, R.raw.bt_im_84, R.raw.bt_im_85, R.raw.bt_im_86, R.raw.bt_im_87, R.raw.bt_im_88, R.raw.bt_im_89, R.raw.bt_im_90, R.raw.bt_im_91, R.raw.bt_im_92, R.raw.bt_im_93, R.raw.bt_im_94, R.raw.bt_im_95, R.raw.bt_im_96, R.raw.bt_im_97, R.raw.bt_im_98, R.raw.bt_im_99, R.raw.bt_im_100, R.raw.bt_im_101, R.raw.bt_im_102, R.raw.bt_im_103, R.raw.bt_im_104, R.raw.bt_im_105, R.raw.bt_im_106, R.raw.bt_im_107, R.raw.bt_im_108, R.raw.bt_im_109, R.raw.bt_im_110, R.raw.bt_im_111, R.raw.bt_im_112, R.raw.bt_im_113, R.raw.bt_im_114, R.raw.bt_im_115, R.raw.bt_im_116, R.raw.bt_im_117, R.raw.bt_im_118, R.raw.bt_im_119, R.raw.gz_im_120, R.raw.gz_im_121, R.raw.gz_im_122, R.raw.gz_im_123};

    static /* synthetic */ boolean lambda$onCreate$0(View view, MotionEvent motionEvent) {
        return true;
    }

    private void readHex() {
    }

    int calcCrc8(int i, int i2) {
        for (int i3 = 1; i3 <= 8; i3++) {
            int i4 = i2 & 1;
            i2 >>= 1;
            if ((i & 1) != i4) {
                i2 ^= 161;
            }
            i >>= 1;
        }
        return i2;
    }

    public CheckUpdateActivity() {
        int[] iArr = {R.raw.gd_im_0, R.raw.gd_im_1, R.raw.gd_im_2, R.raw.gd_im_3, R.raw.gd_im_4, R.raw.gd_im_5, R.raw.gd_im_6, R.raw.gd_im_7, R.raw.gd_im_8, R.raw.gd_im_9, R.raw.gd_im_10, R.raw.gd_im_11, R.raw.gd_im_12, R.raw.gd_im_13, R.raw.gd_im_14, R.raw.gd_im_15, R.raw.gd_im_16, R.raw.gd_im_17, R.raw.gd_im_18, R.raw.gd_im_19, R.raw.gd_im_20, R.raw.gd_im_21, R.raw.gd_im_22, R.raw.gd_im_23, R.raw.gd_im_24, R.raw.gd_im_25, R.raw.gd_im_26, R.raw.gd_im_27, R.raw.gd_im_28, R.raw.gd_im_29, R.raw.gd_im_30, R.raw.gd_im_31, R.raw.gd_im_32, R.raw.gd_im_33, R.raw.gd_im_34, R.raw.gd_im_35, R.raw.gd_im_36, R.raw.gd_im_37, R.raw.gd_im_38, R.raw.gd_im_39, R.raw.gd_im_40, R.raw.gd_im_41, R.raw.gd_im_42, R.raw.gd_im_43, R.raw.gd_im_44, R.raw.gd_im_45, R.raw.gd_im_46, R.raw.gd_im_47, R.raw.gd_im_48, R.raw.gd_im_49, R.raw.gd_im_50, R.raw.gd_im_51, R.raw.gd_im_52, R.raw.gd_im_53, R.raw.gd_im_54, R.raw.gd_im_55, R.raw.gd_im_56, R.raw.gd_im_57, R.raw.gd_im_58, R.raw.gd_im_59, R.raw.gd_im_60, R.raw.gd_im_61, R.raw.gd_im_62, R.raw.gd_im_63, R.raw.gd_im_64, R.raw.gd_im_65, R.raw.gd_im_66, R.raw.gd_im_67, R.raw.gd_im_68, R.raw.gd_im_69, R.raw.gd_im_70, R.raw.gd_im_71, R.raw.gd_im_72, R.raw.gd_im_73, R.raw.gd_im_74, R.raw.gd_im_75, R.raw.gd_im_76, R.raw.gd_im_77, R.raw.gd_im_78, R.raw.gd_im_79, R.raw.gd_im_80, R.raw.gd_im_81, R.raw.gd_im_82, R.raw.gd_im_83, R.raw.gd_im_84, R.raw.gd_im_85, R.raw.gd_im_86, R.raw.gd_im_87, R.raw.gd_im_88, R.raw.gd_im_89, R.raw.gd_im_90, R.raw.gd_im_91, R.raw.gd_im_92, R.raw.gd_im_93, R.raw.gd_im_94, R.raw.gd_im_95, R.raw.gd_im_96, R.raw.gd_im_97, R.raw.gd_im_98, R.raw.gd_im_99, R.raw.gd_im_100, R.raw.gd_im_101, R.raw.gd_im_102, R.raw.gd_im_103, R.raw.gd_im_104, R.raw.gd_im_105, R.raw.gd_im_106, R.raw.gd_im_107, R.raw.gd_im_108, R.raw.gd_im_109, R.raw.gd_im_110, R.raw.gd_im_111, R.raw.gd_im_112, R.raw.gd_im_113, R.raw.gd_im_114, R.raw.gd_im_115, R.raw.gd_im_116, R.raw.gd_im_117, R.raw.gd_im_118, R.raw.gd_im_119};
        this.IMAGES_2 = iArr;
        this.IMAGES_1 = new int[]{R.raw.st_im_0, R.raw.gd_im_1, R.raw.st_im_2, R.raw.st_im_3, R.raw.st_im_4, R.raw.st_im_5, R.raw.st_im_6, R.raw.st_im_7, R.raw.st_im_8, R.raw.st_im_9, R.raw.st_im_10, R.raw.st_im_11, R.raw.st_im_12, R.raw.st_im_13, R.raw.st_im_14, R.raw.st_im_15, R.raw.st_im_16, R.raw.st_im_17, R.raw.st_im_18, R.raw.st_im_19, R.raw.st_im_20, R.raw.st_im_21, R.raw.st_im_22, R.raw.st_im_23, R.raw.st_im_24, R.raw.st_im_25, R.raw.st_im_26, R.raw.st_im_27, R.raw.st_im_28, R.raw.st_im_29, R.raw.st_im_30, R.raw.st_im_31, R.raw.st_im_32, R.raw.st_im_33, R.raw.st_im_34, R.raw.st_im_35, R.raw.st_im_36, R.raw.st_im_37, R.raw.st_im_38, R.raw.st_im_39, R.raw.st_im_40, R.raw.st_im_41, R.raw.st_im_42, R.raw.st_im_43, R.raw.st_im_44, R.raw.st_im_45, R.raw.st_im_46, R.raw.st_im_47, R.raw.st_im_48, R.raw.st_im_49, R.raw.st_im_50, R.raw.st_im_51, R.raw.st_im_52, R.raw.st_im_53, R.raw.st_im_54, R.raw.st_im_55, R.raw.st_im_56, R.raw.st_im_57, R.raw.st_im_58, R.raw.st_im_59, R.raw.st_im_60, R.raw.st_im_61, R.raw.st_im_62, R.raw.st_im_63, R.raw.st_im_64, R.raw.st_im_65, R.raw.st_im_66, R.raw.st_im_67, R.raw.st_im_68, R.raw.st_im_69, R.raw.st_im_70, R.raw.st_im_71, R.raw.st_im_72, R.raw.st_im_73, R.raw.st_im_74, R.raw.st_im_75, R.raw.st_im_76, R.raw.st_im_77, R.raw.st_im_78, R.raw.st_im_79, R.raw.st_im_80, R.raw.st_im_81, R.raw.st_im_82, R.raw.st_im_83, R.raw.st_im_84, R.raw.st_im_85, R.raw.st_im_86, R.raw.st_im_87, R.raw.st_im_88, R.raw.st_im_89, R.raw.st_im_90};
        this.IMAGES = iArr;
        this.palitra = new Palitra[65536];
    }

    public class ListFirmwares {
        int counter;
        String description;
        int endAddrCrc;
        int fileName;
        boolean isAddInfo;
        String name;
        int startAddrCrc;
        int startAddrFirmware;
        String version;

        public ListFirmwares() {
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        int[] intArray;
        super.onCreate(bundle);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            intArray = extras.getIntArray(Intents.INTENT_RX_UPDATE_ARRAY);
            this.typeDevice = extras.getInt(Intents.INTENT_TYPE_DEVICE);
            this.versionPanel = extras.getString("VERSION_PANEL");
            this.versionHeater = extras.getString("VERSION_HEATER");
        } else {
            intArray = null;
        }
        setRequestedOrientation(1);
        if (intArray == null) {
            if (getSupportActionBar() != null) {
                getSupportActionBar().hide();
            }
            StatusBarUtils.setupTransparentStatusBar(this);
            setContentView(R.layout.activity_check_update);
            getWindow().addFlags(128);
            setBroadcast();
            this.PicMemory = new byte[262144];
            for (int i = 0; i < 262144; i++) {
                this.PicMemory[i] = -1;
            }
            this.imageMemory = new byte[524288];
            this.dataMemory = new byte[2097152];
            this.adapterListPanel = null;
            this.text_updateInfo1 = (TextView) findViewById(R.id.text_updateInfo1);
            this.text_updateInfo2 = (TextView) findViewById(R.id.text_updateInfo2);
            this.text_updateInfo3 = (TextView) findViewById(R.id.text_updateInfo3);
            this.text_updateInfo = (TextView) findViewById(R.id.text_updateInfo);
            SeekBar seekBar = (SeekBar) findViewById(R.id.seek_updateInfo);
            this.seek_updateInfo = seekBar;
            seekBar.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda62
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return CheckUpdateActivity.lambda$onCreate$0(view, motionEvent);
                }
            });
            setHandler();
            checkFile();
            listFile();
            viewListPanel();
            return;
        }
        setUpdate(intArray);
        finish();
    }

    private void setHandler() {
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.mTimer = timer2;
        timer2.schedule(new AnonymousClass1(), 100L, 100L);
    }

    /* JADX INFO: renamed from: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$1, reason: invalid class name */
    class AnonymousClass1 extends TimerTask {
        AnonymousClass1() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (CheckUpdateActivity.isAction) {
                if (CheckUpdateActivity.this.text_updateInfo1 != null) {
                    if (Terminal.connected == Terminal.Connected.True) {
                        CheckUpdateActivity.this.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$1$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m619xaef93d2b();
                            }
                        });
                    } else {
                        CheckUpdateActivity.this.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$1$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m620xfcb8b52c();
                            }
                        });
                    }
                }
                if (CheckUpdateActivity.this.updateProgress > CheckUpdateActivity.this.posUpdateProgress) {
                    CheckUpdateActivity checkUpdateActivity = CheckUpdateActivity.this;
                    checkUpdateActivity.posUpdateProgress = checkUpdateActivity.updateProgress;
                    CheckUpdateActivity.this.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$1$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m621x4a782d2d();
                        }
                    });
                } else if (CheckUpdateActivity.this.updateProgress == 0) {
                    CheckUpdateActivity checkUpdateActivity2 = CheckUpdateActivity.this;
                    checkUpdateActivity2.posUpdateProgress = checkUpdateActivity2.updateProgress;
                    CheckUpdateActivity.this.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$1$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m622x9837a52e();
                        }
                    });
                }
            }
        }

        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-activities-update-ble-CheckUpdateActivity$1, reason: not valid java name */
        /* synthetic */ void m619xaef93d2b() {
            CheckUpdateActivity.this.text_updateInfo1.setText(CheckUpdateActivity.this.getString(R.string.update_connected));
        }

        /* JADX INFO: renamed from: lambda$run$1$com-ddinform-advers-activities-update-ble-CheckUpdateActivity$1, reason: not valid java name */
        /* synthetic */ void m620xfcb8b52c() {
            CheckUpdateActivity.this.text_updateInfo1.setText(CheckUpdateActivity.this.getString(R.string.update_disconnected));
        }

        /* JADX INFO: renamed from: lambda$run$2$com-ddinform-advers-activities-update-ble-CheckUpdateActivity$1, reason: not valid java name */
        /* synthetic */ void m621x4a782d2d() {
            CheckUpdateActivity.this.seek_updateInfo.setProgress(CheckUpdateActivity.this.posUpdateProgress);
            CheckUpdateActivity.this.text_updateInfo.setText(CheckUpdateActivity.this.posUpdateProgress + "%");
        }

        /* JADX INFO: renamed from: lambda$run$3$com-ddinform-advers-activities-update-ble-CheckUpdateActivity$1, reason: not valid java name */
        /* synthetic */ void m622x9837a52e() {
            CheckUpdateActivity.this.seek_updateInfo.setProgress(CheckUpdateActivity.this.posUpdateProgress);
            CheckUpdateActivity.this.text_updateInfo.setText(CheckUpdateActivity.this.posUpdateProgress + "%");
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        isAction = true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        isAction = false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        BroadcastReceiver broadcastReceiver = this.br;
        if (broadcastReceiver != null) {
            unregisterReceiver(broadcastReceiver);
        }
        BroadcastReceiver broadcastReceiver2 = this.broad_rec;
        if (broadcastReceiver2 != null) {
            unregisterReceiver(broadcastReceiver2);
        }
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
            this.mTimer.purge();
        }
        Timer timer2 = this.modemTimer;
        if (timer2 != null) {
            timer2.cancel();
            this.modemTimer.purge();
        }
        ArrayList<HashMap<String, Object>> arrayList = this.arrayListPanel;
        if (arrayList != null) {
            arrayList.clear();
        }
        ArrayList<HashMap<String, Object>> arrayList2 = this.arrayListHeater;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        ArrayList<String> arrayList3 = this.listFirmwarePanel;
        if (arrayList3 != null) {
            arrayList3.clear();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    protected void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
    }

    public void sendByte(final int i, final int i2) {
        new Thread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda61
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m618xd23bdd1e(i2, i);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$sendByte$1$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m618xd23bdd1e(int i, int i2) {
        byte[] bArr = new byte[20];
        for (int i3 = 0; i3 < i; i3 += 16) {
            bArr[0] = -91;
            int i4 = i2 + i3;
            bArr[1] = (byte) (i4 & 255);
            bArr[2] = (byte) ((i4 >> 8) & 255);
            bArr[3] = (byte) ((i4 >> 16) & 255);
            for (int i5 = 0; i5 < 16; i5++) {
                bArr[i5 + 4] = this.PicMemory[this.startAddr + i2 + i3 + i5];
            }
            Terminal.sendArray(bArr, TAG);
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis < 50 && Terminal.service.socket.writePending) {
            }
            if (i3 == 2032) {
                for (int i6 = 0; i6 < 16; i6++) {
                }
            }
        }
        bArr[0] = -90;
        bArr[1] = 0;
        bArr[2] = 0;
        bArr[3] = 0;
        Terminal.sendArray(bArr, TAG);
    }

    public void onClickCancel(View view) {
        finish();
    }

    public void downloadModem(String str) {
        if (this.text_updateInfo2 == null || this.text_updateInfo3 == null) {
            return;
        }
        enableMainButtons(false);
        readBin(getResources().openRawResource(R.raw.modem_2_0_2_15));
        calcCrc(this.listFirmwares.get(this.positionListFirmwares).startAddrCrc, this.listFirmwares.get(this.positionListFirmwares).endAddrCrc);
        this.text_updateInfo3.setText(((((("" + String.format("%02X", Integer.valueOf(this.PicMemory[this.listFirmwares.get(this.positionListFirmwares).startAddrCrc] & UByte.MAX_VALUE))) + String.format("%02X", Integer.valueOf(this.PicMemory[this.listFirmwares.get(this.positionListFirmwares).startAddrCrc + 1] & UByte.MAX_VALUE))) + String.format("%02X", Integer.valueOf(this.PicMemory[this.listFirmwares.get(this.positionListFirmwares).startAddrCrc + 2] & UByte.MAX_VALUE))) + String.format("%02X", Integer.valueOf(this.PicMemory[this.listFirmwares.get(this.positionListFirmwares).startAddrCrc + 3] & UByte.MAX_VALUE))) + String.format("%02X", Integer.valueOf(this.PicMemory[this.listFirmwares.get(this.positionListFirmwares).startAddrCrc + 4] & UByte.MAX_VALUE))) + String.format("%02X", Integer.valueOf(this.PicMemory[this.listFirmwares.get(this.positionListFirmwares).startAddrCrc + 5] & UByte.MAX_VALUE)));
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_MODEM_NEW_VERSION, str);
        intent.putExtra(Intents.INTENT_MODEM_ENTER_BOOT, true);
        sendBroadcast(intent);
        this.updateProgress = 0;
        this.stateModem = 0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Timer timer = this.modemTimer;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = new Timer();
        this.modemTimer = timer2;
        timer2.schedule(new AnonymousClass2(str, jCurrentTimeMillis), 1000L, 1000L);
    }

    /* JADX INFO: renamed from: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$2, reason: invalid class name */
    class AnonymousClass2 extends TimerTask {
        final /* synthetic */ long val$time;
        final /* synthetic */ String val$version;

        AnonymousClass2(String str, long j) {
            this.val$version = str;
            this.val$time = j;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (CheckUpdateActivity.this.versionModem != null) {
                if (!CheckUpdateActivity.this.versionModem.contains(".")) {
                    try {
                        int i = Integer.parseInt(CheckUpdateActivity.this.versionModem.trim());
                        CheckUpdateActivity checkUpdateActivity = CheckUpdateActivity.this;
                        checkUpdateActivity.updateProgress = (i * 100) / ((checkUpdateActivity.endAddr - CheckUpdateActivity.this.startAddr) / 16);
                        CheckUpdateActivity.this.stateModem = 1;
                    } catch (NumberFormatException e) {
                        System.out.println("NumberFormatException: " + e.getMessage());
                    }
                    if (CheckUpdateActivity.this.updateProgress == 0) {
                        CheckUpdateActivity.this.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$2$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m623xaef93d2c();
                            }
                        });
                    } else if (CheckUpdateActivity.this.updateProgress < 100) {
                        CheckUpdateActivity checkUpdateActivity2 = CheckUpdateActivity.this;
                        final String str = this.val$version;
                        checkUpdateActivity2.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$2$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m624xfcb8b52d(str);
                            }
                        });
                    } else {
                        CheckUpdateActivity.this.stateModem = 2;
                        CheckUpdateActivity.this.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$2$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m625x4a782d2e();
                            }
                        });
                        CheckUpdateActivity.this.enableMainButtons(true);
                        CheckUpdateActivity.this.modemTimer.cancel();
                    }
                } else {
                    CheckUpdateActivity checkUpdateActivity3 = CheckUpdateActivity.this;
                    final String str2 = this.val$version;
                    checkUpdateActivity3.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$2$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m626x9837a52f(str2);
                        }
                    });
                    if (CheckUpdateActivity.this.stateModem == 1) {
                        CheckUpdateActivity.this.stateModem = 2;
                        CheckUpdateActivity.this.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$2$$ExternalSyntheticLambda4
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m627xe5f71d30();
                            }
                        });
                        CheckUpdateActivity.this.enableMainButtons(true);
                        CheckUpdateActivity.this.modemTimer.cancel();
                    }
                }
            }
            if (System.currentTimeMillis() - this.val$time > 300000) {
                CheckUpdateActivity.this.enableMainButtons(true);
                CheckUpdateActivity.this.modemTimer.cancel();
            }
        }

        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-activities-update-ble-CheckUpdateActivity$2, reason: not valid java name */
        /* synthetic */ void m623xaef93d2c() {
            CheckUpdateActivity.this.text_updateInfo2.setText(CheckUpdateActivity.this.getString(R.string.update_waiting_bootloader));
        }

        /* JADX INFO: renamed from: lambda$run$1$com-ddinform-advers-activities-update-ble-CheckUpdateActivity$2, reason: not valid java name */
        /* synthetic */ void m624xfcb8b52d(String str) {
            CheckUpdateActivity.this.text_updateInfo2.setText(CheckUpdateActivity.this.getString(R.string.update_download_firmware) + str);
        }

        /* JADX INFO: renamed from: lambda$run$2$com-ddinform-advers-activities-update-ble-CheckUpdateActivity$2, reason: not valid java name */
        /* synthetic */ void m625x4a782d2e() {
            CheckUpdateActivity.this.text_updateInfo2.setText(CheckUpdateActivity.this.getString(R.string.update_upgraded));
            CheckUpdateActivity.this.updateProgress = 0;
        }

        /* JADX INFO: renamed from: lambda$run$3$com-ddinform-advers-activities-update-ble-CheckUpdateActivity$2, reason: not valid java name */
        /* synthetic */ void m626x9837a52f(String str) {
            CheckUpdateActivity.this.text_updateInfo2.setText(CheckUpdateActivity.this.getString(R.string.update_download_firmware) + str);
            CheckUpdateActivity.this.updateProgress = 0;
        }

        /* JADX INFO: renamed from: lambda$run$4$com-ddinform-advers-activities-update-ble-CheckUpdateActivity$2, reason: not valid java name */
        /* synthetic */ void m627xe5f71d30() {
            CheckUpdateActivity.this.text_updateInfo2.setText(CheckUpdateActivity.this.getString(R.string.update_upgraded));
            CheckUpdateActivity.this.updateProgress = 0;
        }
    }

    public void downloadImages(int i, final boolean z) {
        if (this.text_updateInfo2 == null || this.text_updateInfo3 == null) {
            return;
        }
        new Thread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda34
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m603x61d79cd2(z);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$downloadImages$5$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m603x61d79cd2(boolean z) {
        byte[] bArr = new byte[20];
        enableMainButtons(false);
        this.isPacketOk = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (System.currentTimeMillis() - jCurrentTimeMillis < 3000 && !this.isPacketOk) {
        }
        if (!this.isPacketOk) {
            runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda35
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m600x8729100f();
                }
            });
            bArr[0] = 3;
            bArr[1] = -91;
            bArr[2] = 0;
            bArr[3] = 0;
            bArr[4] = 0;
            Terminal.sendArray(bArr, TAG);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis2 < 50 && Terminal.service.socket.writePending) {
            }
        }
        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda36
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m601x7ab89450();
            }
        });
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        while (System.currentTimeMillis() - jCurrentTimeMillis3 < 30000 && !this.isPacketOk) {
        }
        if (this.isPacketOk) {
            runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda37
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m602x6e481891();
                }
            });
            int i = this.versionBootloaderB;
            int i2 = this.versionBootloaderA;
            if ((i2 == 13 || i2 == 14 || i2 == 15) && i >= 3) {
                downloadImagesWithCompression(2, z);
            } else {
                downloadImagesSimple(5);
            }
        }
    }

    /* JADX INFO: renamed from: lambda$downloadImages$2$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m600x8729100f() {
        this.text_updateInfo2.setText("enter to bootloader");
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImages$3$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m601x7ab89450() {
        this.text_updateInfo2.setText("wait bootloader");
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImages$4$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m602x6e481891() {
        this.text_updateInfo3.setText("version bootloader: " + this.versionBootloader);
        this.updateProgress = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v32 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19, types: [int] */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6, types: [int] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v6, types: [int] */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v8 */
    public void downloadImagesSimple(int i) {
        char c;
        char c2;
        char c3;
        char c4;
        char c5;
        byte b;
        int i2;
        byte b2;
        byte b3;
        byte b4;
        char c6;
        int i3;
        ?? r12;
        byte[] bArr = new byte[20];
        boolean z = false;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int length = this.IMAGES.length;
            c = 11;
            c2 = 23;
            c3 = 22;
            c4 = 18;
            c5 = 19;
            b = 3;
            i2 = 8;
            b2 = UByte.MAX_VALUE;
            if (i4 >= length || readBmp(getResources().openRawResource(this.IMAGES[i4])) == 0) {
                break;
            }
            byte[] bArr2 = this.PicMemory;
            i5 += (((bArr2[18] & UByte.MAX_VALUE) + ((bArr2[19] & UByte.MAX_VALUE) << 8)) * ((bArr2[22] & UByte.MAX_VALUE) + ((bArr2[23] & UByte.MAX_VALUE) << 8)) * 3) + 11;
            i4++;
        }
        final int i6 = 0;
        while (true) {
            runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda15
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m604xf6e3c525(i6);
                }
            });
            if (readBmp(getResources().openRawResource(this.IMAGES[i6])) == 0) {
                runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda16
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m605xea734966();
                    }
                });
                b3 = z ? 1 : 0;
                b4 = b;
                break;
            }
            byte[] bArr3 = this.PicMemory;
            char c7 = c;
            char c8 = c2;
            int i7 = (bArr3[c4] & b2) + ((bArr3[c5] & b2) << i2);
            int i8 = (bArr3[c3] & b2) + ((bArr3[c8] & b2) << i2);
            int i9 = z ? 1 : 0;
            for (int i10 = i7 - 1; i10 >= 0; i10--) {
                int i11 = i8 - 1;
                while (i11 >= 0) {
                    char c9 = c3;
                    byte[] bArr4 = this.PicMemory;
                    char c10 = c4;
                    int i12 = (i11 * i7 * 3) + (i10 * 3) + ((i7 % 4) * i11) + (bArr4[10] & b2);
                    byte[] bArr5 = this.imageMemory;
                    bArr5[i9] = bArr4[i12 + 2];
                    int i13 = i9 + 2;
                    bArr5[i9 + 1] = bArr4[i12 + 1];
                    i9 += 3;
                    bArr5[i13] = bArr4[i12];
                    i11--;
                    c3 = c9;
                    c4 = c10;
                }
            }
            char c11 = c3;
            char c12 = c4;
            int i14 = i7 * i8 * b;
            int i15 = z ? 1 : 0;
            int i16 = i15 == true ? 1 : 0;
            while (true) {
                if (i15 >= i14) {
                    c6 = c5;
                    break;
                }
                this.dataMemory[i16] = this.imageMemory[i15];
                int i17 = z ? 1 : 0;
                while (true) {
                    if (i17 >= b2) {
                        c6 = c5;
                        break;
                    }
                    c6 = c5;
                    if (this.imageMemory[i15] != this.dataMemory[i16]) {
                        break;
                    }
                    i17++;
                    i15++;
                    if (i15 >= i14) {
                        break;
                    } else {
                        c5 = c6;
                    }
                }
                this.dataMemory[i16 + 1] = (byte) i17;
                i16 += 2;
                if (i15 >= i14) {
                    break;
                } else {
                    c5 = c6;
                }
            }
            runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda17
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m606xde02cda7();
                }
            });
            bArr[z ? 1 : 0] = -73;
            bArr[1] = (byte) (i16 & 255);
            bArr[2] = (byte) ((i16 >> 8) & b2);
            bArr[b] = (byte) ((i16 >> 16) & b2);
            byte[] bArr6 = this.PicMemory;
            bArr[4] = bArr6[c12];
            bArr[5] = bArr6[c6];
            bArr[6] = bArr6[c11];
            bArr[7] = bArr6[c8];
            bArr[i2] = (byte) (i14 & 255);
            bArr[9] = (byte) ((i14 >> 8) & b2);
            bArr[10] = (byte) ((i14 >> 16) & b2);
            bArr[c7] = (byte) i6;
            bArr[12] = (byte) (i5 & 255);
            bArr[13] = (byte) ((i5 >> 8) & b2);
            bArr[14] = (byte) ((i5 >> 16) & b2);
            Terminal.sendArray(bArr, TAG);
            while (System.currentTimeMillis() - System.currentTimeMillis() < 50) {
            }
            this.lastPacket = -1;
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis < 30000 && this.lastPacket != 183) {
            }
            if (this.lastPacket == 183) {
                runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda18
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m607xd19251e8(i6);
                    }
                });
                this.needAddress = -1;
                int i18 = i * 2;
                int i19 = z ? 1 : 0;
                ?? r10 = i19 == true ? 1 : 0;
                ?? r3 = z;
                while (true) {
                    if (i19 < i14) {
                        bArr[r3] = -75;
                        bArr[1] = (byte) (i19 & 255);
                        bArr[2] = (byte) ((i19 >> 8) & b2);
                        bArr[b] = (byte) ((i19 >> 16) & b2);
                        ?? r11 = r3;
                        b4 = b;
                        ?? r13 = r11;
                        ?? r14 = r11;
                        while (r14 < 15) {
                            ?? r15 = i19 + r14;
                            if (r15 >= i14) {
                                bArr[r14 + 4] = -1;
                            } else {
                                bArr[r14 + 4] = this.imageMemory[r15];
                            }
                            int i20 = r13 + bArr[r14 + 4];
                            r14++;
                            r13 = i20;
                        }
                        bArr[c6] = (byte) (r13 & 255);
                        int i21 = (r10 == true ? 1 : 0) + 1;
                        if (i21 >= this.listFirmwares.get(this.positionListFirmwares).counter) {
                            i19 += 15;
                            r12 = r3;
                        } else {
                            r12 = i21;
                        }
                        int i22 = i19;
                        Terminal.sendArray(bArr, TAG);
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        while (true) {
                            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
                            i3 = i6;
                            if (jCurrentTimeMillis3 >= i && jCurrentTimeMillis3 >= i18) {
                                break;
                            } else {
                                i6 = i3;
                            }
                        }
                        this.updateProgress = ((i22 == true ? 1 : 0) * 100) / i14;
                        int i23 = this.needAddress;
                        if (i23 != -1) {
                            this.needAddress = -1;
                            i19 = i23;
                        } else {
                            i19 = i22 == true ? 1 : 0;
                        }
                        r10 = r12;
                    } else {
                        i3 = i6;
                        b4 = b;
                        this.isPacketOk = r3;
                        long jCurrentTimeMillis4 = System.currentTimeMillis();
                        while (System.currentTimeMillis() - jCurrentTimeMillis4 < 30000 && !this.isPacketOk) {
                        }
                        if (this.isPacketOk && (i19 = this.needAddress) == -1) {
                            break;
                        }
                    }
                    b = b4;
                    i6 = i3;
                    r3 = 0;
                    b2 = UByte.MAX_VALUE;
                    r10 = r10;
                }
            } else {
                i3 = i6;
                b4 = b;
            }
            i6 = i3 + 1;
            if (i6 >= this.IMAGES.length) {
                b3 = 0;
                break;
            }
            c = c7;
            c2 = c8;
            c5 = c6;
            b = b4;
            c3 = c11;
            c4 = c12;
            z = false;
            i2 = 8;
            b2 = UByte.MAX_VALUE;
        }
        bArr[b3] = b4;
        bArr[1] = -86;
        bArr[2] = b3;
        bArr[b4] = b3;
        bArr[4] = b3;
        Terminal.sendArray(bArr, TAG);
    }

    /* JADX INFO: renamed from: lambda$downloadImagesSimple$6$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m604xf6e3c525(int i) {
        this.text_updateInfo2.setText("open file: " + i);
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesSimple$7$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m605xea734966() {
        this.text_updateInfo2.setText("complete");
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesSimple$8$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m606xde02cda7() {
        this.text_updateInfo2.setText("clear memory");
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesSimple$9$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m607xd19251e8(int i) {
        this.text_updateInfo2.setText("upload image: " + i);
        this.updateProgress = 0;
    }

    class Palitra {
        int color;
        int count;

        Palitra(int i, int i2) {
            this.color = i;
            this.count = i2;
        }
    }

    private void toSwap(int i, int i2) {
        Palitra[] palitraArr = this.palitra;
        Palitra palitra = palitraArr[i];
        palitraArr[i] = palitraArr[i2];
        palitraArr[i2] = palitra;
    }

    public void bubbleSorterMaxToMin(int i) {
        int i2 = i - 1;
        for (int i3 = i2; i3 >= 1; i3--) {
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i4 + 1;
                if (this.palitra[i4].count < this.palitra[i5].count) {
                    toSwap(i4, i5);
                }
                i4 = i5;
            }
            this.updateProgress = (((i - i3) - 1) * 100) / i2;
        }
    }

    public void downloadImagesWithCompression(final int i, final boolean z) {
        if (this.text_updateInfo2 == null || this.text_updateInfo3 == null) {
            return;
        }
        new Thread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda56
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m616x40eb856c(z, i);
            }
        }).start();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0370  */
    /* JADX WARN: Code duplicated, block: B:103:0x0373  */
    /* JADX WARN: Code duplicated, block: B:106:0x0396  */
    /* JADX WARN: Code duplicated, block: B:108:0x03af A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:111:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:114:0x03bf A[EDGE_INSN: B:114:0x03bf->B:117:0x03ea BREAK  A[LOOP:17: B:110:0x03b3->B:116:0x03e7]] */
    /* JADX WARN: Code duplicated, block: B:115:0x03da A[EDGE_INSN: B:115:0x03da->B:117:0x03ea BREAK  A[LOOP:17: B:110:0x03b3->B:116:0x03e7]] */
    /* JADX WARN: Code duplicated, block: B:116:0x03e7 A[LOOP:17: B:110:0x03b3->B:116:0x03e7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:118:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:120:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:122:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:125:0x0404 A[EDGE_INSN: B:125:0x0404->B:129:0x0435 BREAK  A[LOOP:18: B:121:0x03f8->B:127:0x042e]] */
    /* JADX WARN: Code duplicated, block: B:126:0x041f A[EDGE_INSN: B:126:0x041f->B:129:0x0435 BREAK  A[LOOP:18: B:121:0x03f8->B:127:0x042e]] */
    /* JADX WARN: Code duplicated, block: B:127:0x042e A[LOOP:18: B:121:0x03f8->B:127:0x042e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:130:0x0438  */
    /* JADX WARN: Code duplicated, block: B:134:0x0447  */
    /* JADX WARN: Code duplicated, block: B:136:0x044b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0455  */
    /* JADX WARN: Code duplicated, block: B:140:0x046e  */
    /* JADX WARN: Code duplicated, block: B:141:0x047b A[LOOP:19: B:135:0x0449->B:141:0x047b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:212:0x019a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x018b A[EDGE_INSN: B:218:0x018b->B:55:0x018b BREAK  A[LOOP:8: B:47:0x0166->B:51:0x017a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x047e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x02c7 A[EDGE_INSN: B:232:0x02c7->B:94:0x02c7 BREAK  A[LOOP:13: B:79:0x0283->B:93:0x02c2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x02c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x02b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x03bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x0402 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x0453 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x0106  */
    /* JADX WARN: Code duplicated, block: B:42:0x010a A[LOOP:6: B:41:0x0108->B:42:0x010a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x014f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0168  */
    /* JADX WARN: Code duplicated, block: B:51:0x017a A[LOOP:8: B:47:0x0166->B:51:0x017a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:54:0x0182  */
    /* JADX WARN: Code duplicated, block: B:57:0x0190  */
    /* JADX WARN: Code duplicated, block: B:74:0x023c  */
    /* JADX WARN: Code duplicated, block: B:76:0x0240 A[LOOP:12: B:75:0x023e->B:76:0x0240, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x0285  */
    /* JADX WARN: Code duplicated, block: B:82:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:84:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:88:0x02b6 A[EDGE_INSN: B:88:0x02b6->B:90:0x02be BREAK  A[LOOP:14: B:83:0x02a8->B:89:0x02b9]] */
    /* JADX WARN: Code duplicated, block: B:89:0x02b9 A[LOOP:14: B:83:0x02a8->B:89:0x02b9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:92:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:96:0x02cd A[LOOP:15: B:95:0x02cb->B:96:0x02cd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x02e5  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: lambda$downloadImagesWithCompression$18$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m616x40eb856c(boolean z, int i) {
        boolean z2;
        long j;
        char c;
        int i2;
        char c2;
        byte b;
        int i3;
        byte b2;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int iCalcCrc8;
        byte[] bArr;
        int i12;
        byte b3;
        int i13;
        byte b4;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        Palitra[] palitraArr;
        int i33;
        byte[] bArr2 = new byte[20];
        int i34 = 0;
        enableMainButtons(false);
        long j2 = 50;
        char c3 = 4;
        byte b5 = 3;
        byte b6 = 2;
        byte b7 = 1;
        if (!this.isPacketOk) {
            runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m608xa46f6364();
                }
            });
            bArr2[0] = 3;
            bArr2[1] = -91;
            bArr2[2] = 0;
            bArr2[3] = 0;
            bArr2[4] = 0;
            Terminal.sendArray(bArr2, TAG);
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis < 50 && Terminal.service.socket.writePending) {
            }
            this.isPacketOk = false;
            while (System.currentTimeMillis() - System.currentTimeMillis() < 1000) {
            }
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_START_SCAN, true);
            sendBroadcast(intent);
            while (System.currentTimeMillis() - System.currentTimeMillis() < 2000) {
            }
            sendBroadcast(intent);
            while (System.currentTimeMillis() - System.currentTimeMillis() < 3000) {
            }
            sendBroadcast(intent);
        }
        if (this.isPacketOk) {
            runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda7
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m609x97fee7a5();
                }
            });
            runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda8
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m610x8b8e6be6();
                }
            });
            byte b8 = UByte.MAX_VALUE;
            int length = !z ? this.IMAGES.length : 255;
            int i35 = 0;
            int i36 = 0;
            int i37 = 0;
            while (true) {
                j = j2;
                c = 18;
                i2 = 8;
                if (i35 >= length) {
                    c2 = c3;
                    b = b5;
                    break;
                }
                if (z) {
                    c2 = c3;
                    b = b5;
                    if (readBmpFile(i35) == 0) {
                        break;
                        break;
                    }
                    byte[] bArr3 = this.PicMemory;
                    i26 = (bArr3[18] & UByte.MAX_VALUE) + ((bArr3[19] & UByte.MAX_VALUE) << 8);
                    byte b9 = b6;
                    i27 = (bArr3[22] & UByte.MAX_VALUE) + ((bArr3[23] & UByte.MAX_VALUE) << 8);
                    byte b10 = bArr3[10];
                    i36 += (i26 * i27 * 3) + 11;
                    i29 = i34;
                    for (i28 = i26 - 1; i28 >= 0; i28--) {
                        i33 = i27 - 1;
                        while (i33 >= 0) {
                            int i38 = i2;
                            byte[] bArr4 = this.PicMemory;
                            int i39 = i34;
                            int i40 = (i33 * i26 * 3) + (i28 * 3) + ((i26 % 4) * i33) + (bArr4[10] & UByte.MAX_VALUE);
                            byte[] bArr5 = this.imageMemory;
                            bArr5[i29] = bArr4[i40 + 2];
                            int i41 = i29 + 2;
                            bArr5[i29 + 1] = bArr4[i40 + 1];
                            i29 += 3;
                            bArr5[i41] = bArr4[i40];
                            i33--;
                            i2 = i38;
                            i34 = i39;
                        }
                    }
                    i30 = i34;
                    while (i34 < i29) {
                        byte[] bArr6 = this.imageMemory;
                        i31 = (bArr6[i34] & UByte.MAX_VALUE) + ((bArr6[i34 + 1] & UByte.MAX_VALUE) << 8) + ((bArr6[i34 + 2] & UByte.MAX_VALUE) << 16);
                        i32 = i30;
                        while (true) {
                            if (i32 < i37) {
                                palitraArr = this.palitra;
                                if (i37 < palitraArr.length) {
                                    break;
                                    break;
                                }
                                palitraArr[i37] = new Palitra(i31, 1);
                                i37++;
                                break;
                                break;
                            }
                            if (this.palitra[i32].color == i31) {
                                this.palitra[i32].count++;
                                break;
                                break;
                            }
                            i32++;
                        }
                        i34 += 3;
                    }
                    if (length > 0) {
                        this.updateProgress = Math.round((i35 * 100) / length);
                    }
                    i35++;
                    j2 = j;
                    c3 = c2;
                    b5 = b;
                    b6 = b9;
                    i34 = i30;
                } else {
                    c2 = c3;
                    b = b5;
                    if (readBmp(getResources().openRawResource(this.IMAGES[i35])) == 0) {
                        break;
                    }
                    byte[] bArr7 = this.PicMemory;
                    i26 = (bArr7[18] & UByte.MAX_VALUE) + ((bArr7[19] & UByte.MAX_VALUE) << 8);
                    byte b11 = b6;
                    i27 = (bArr7[22] & UByte.MAX_VALUE) + ((bArr7[23] & UByte.MAX_VALUE) << 8);
                    byte b12 = bArr7[10];
                    i36 += (i26 * i27 * 3) + 11;
                    i29 = i34;
                    while (i28 >= 0) {
                        i33 = i27 - 1;
                        while (i33 >= 0) {
                            int i310 = i2;
                            byte[] bArr8 = this.PicMemory;
                            int i311 = i34;
                            int i42 = (i33 * i26 * 3) + (i28 * 3) + ((i26 % 4) * i33) + (bArr8[10] & UByte.MAX_VALUE);
                            byte[] bArr9 = this.imageMemory;
                            bArr9[i29] = bArr8[i42 + 2];
                            int i43 = i29 + 2;
                            bArr9[i29 + 1] = bArr8[i42 + 1];
                            i29 += 3;
                            bArr9[i43] = bArr8[i42];
                            i33--;
                            i2 = i310;
                            i34 = i311;
                        }
                    }
                    i30 = i34;
                    while (i34 < i29) {
                        byte[] bArr10 = this.imageMemory;
                        i31 = (bArr10[i34] & UByte.MAX_VALUE) + ((bArr10[i34 + 1] & UByte.MAX_VALUE) << 8) + ((bArr10[i34 + 2] & UByte.MAX_VALUE) << 16);
                        i32 = i30;
                        while (true) {
                            if (i32 < i37) {
                                palitraArr = this.palitra;
                                if (i37 < palitraArr.length) {
                                    break;
                                }
                                palitraArr[i37] = new Palitra(i31, 1);
                                i37++;
                                break;
                            }
                            if (this.palitra[i32].color == i31) {
                                this.palitra[i32].count++;
                                break;
                            }
                            i32++;
                        }
                        i34 += 3;
                    }
                    if (length > 0) {
                        this.updateProgress = Math.round((i35 * 100) / length);
                    }
                    i35++;
                    j2 = j;
                    c3 = c2;
                    b5 = b;
                    b6 = b11;
                    i34 = i30;
                }
            }
            byte b13 = b6;
            runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m611x7f1df027();
                }
            });
            bubbleSorterMaxToMin(i37);
            int i44 = i34;
            int i45 = i44;
            while (i44 < i37) {
                this.dataMemory[i45] = (byte) (this.palitra[i44].color & 255);
                int i46 = i45 + 2;
                this.dataMemory[i45 + 1] = (byte) ((this.palitra[i44].color >> 8) & 255);
                i45 += 3;
                this.dataMemory[i46] = (byte) ((this.palitra[i44].color >> 16) & 255);
                i44++;
            }
            runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m612x72ad7468();
                }
            });
            int i47 = i34;
            int i48 = i47;
            while (i47 < length) {
                if (z) {
                    if (readBmpFile(i47) == 0) {
                        break;
                    }
                    byte[] bArr11 = this.PicMemory;
                    b2 = b7;
                    i4 = (bArr11[c] & b8) + ((bArr11[19] & b8) << 8);
                    i5 = (bArr11[22] & b8) + ((bArr11[23] & b8) << 8);
                    byte b14 = bArr11[10];
                    i7 = i34;
                    for (i6 = i4 - 1; i6 >= 0; i6--) {
                        i25 = i5 - 1;
                        while (i25 >= 0) {
                            byte[] bArr12 = this.PicMemory;
                            int i49 = i47;
                            int i50 = (i25 * i4 * 3) + (i6 * 3) + ((i4 % 4) * i25) + (bArr12[10] & b8);
                            byte[] bArr13 = this.imageMemory;
                            bArr13[i7] = bArr12[i50 + 2];
                            int i51 = i7 + 2;
                            bArr13[i7 + 1] = bArr12[i50 + 1];
                            i7 += 3;
                            bArr13[i51] = bArr12[i50];
                            i25--;
                            i47 = i49;
                        }
                    }
                    int i52 = i47;
                    i8 = i34;
                    i9 = i8;
                    i10 = -1;
                    while (i8 < i7) {
                        int i53 = i8;
                        byte[] bArr14 = this.imageMemory;
                        i23 = (bArr14[i53] & b8) + ((bArr14[i53 + 1] & b8) << 8) + ((bArr14[i53 + 2] & b8) << 16);
                        if (i10 != i23) {
                            for (i24 = i34; i24 < i37; i24++) {
                                if (this.palitra[i24].color == i23) {
                                    if (i24 > 255) {
                                        break;
                                    }
                                    i9 = b2;
                                    break;
                                }
                            }
                            if (i9 != 0) {
                                break;
                                break;
                            }
                            i10 = i23;
                        }
                        i8 = i53 + 3;
                        b8 = UByte.MAX_VALUE;
                    }
                    iCalcCrc8 = 255;
                    for (i11 = i34; i11 < i7; i11++) {
                        iCalcCrc8 = calcCrc8(this.imageMemory[i11] & 255, iCalcCrc8);
                    }
                    bArr = this.dataMemory;
                    i12 = i45 + 1;
                    bArr[i45] = i34;
                    if (i48 != 0) {
                        bArr[i12] = i34;
                        i12 = i45 + 2;
                    }
                    bArr[i12] = i34;
                    bArr[i12 + 1] = -51;
                    bArr[i12 + 2] = b2;
                    bArr[i12 + 3] = -70;
                    bArr[i12 + 4] = b2;
                    bArr[i12 + 5] = i34;
                    bArr[i12 + 6] = b2;
                    bArr[i12 + 7] = (byte) (i4 & 255);
                    bArr[i12 + 8] = b2;
                    bArr[i12 + 9] = (byte) ((i4 >> 8) & 255);
                    bArr[i12 + 10] = b2;
                    bArr[i12 + 11] = (byte) (i5 & 255);
                    bArr[i12 + 12] = b2;
                    bArr[i12 + 13] = (byte) ((i5 >> 8) & 255);
                    bArr[i12 + 14] = b2;
                    bArr[i12 + 15] = (byte) (i7 & 255);
                    bArr[i12 + 16] = b2;
                    bArr[i12 + 17] = (byte) ((i7 >> 8) & 255);
                    bArr[i12 + 18] = b2;
                    bArr[i12 + 19] = (byte) ((i7 >> 16) & 255);
                    bArr[i12 + 20] = b2;
                    bArr[i12 + 21] = (byte) (iCalcCrc8 & 255);
                    int i54 = i12 + 23;
                    bArr[i12 + 22] = b2;
                    if (i9 != 0) {
                        b3 = b13;
                    } else {
                        b3 = b2;
                    }
                    int i55 = i12 + 24;
                    bArr[i54] = b3;
                    i13 = i12 + 25;
                    bArr[i55] = i34;
                    byte[] bArr15 = this.imageMemory;
                    byte b15 = bArr15[i34];
                    b4 = UByte.MAX_VALUE;
                    i14 = (b15 & UByte.MAX_VALUE) + ((bArr15[b2] & UByte.MAX_VALUE) << 8) + ((bArr15[b13] & UByte.MAX_VALUE) << 16);
                    i15 = b;
                    i16 = b2;
                    while (i15 < i7) {
                        byte[] bArr16 = this.imageMemory;
                        int i56 = i15;
                        i19 = (bArr16[i15] & b4) + ((bArr16[i15 + 1] & b4) << 8) + ((bArr16[i56 + 2] & b4) << 16);
                        if (i14 != i19) {
                            if (i16 > 0) {
                                for (i22 = i34; i22 < i37; i22++) {
                                    if (this.palitra[i22].color == i14) {
                                        if (i9 != 0) {
                                            byte[] bArr17 = this.dataMemory;
                                            int i57 = i13 + 1;
                                            bArr17[i13] = (byte) i22;
                                            i13 += 2;
                                            bArr17[i57] = (byte) i16;
                                            break;
                                        }
                                        byte[] bArr18 = this.dataMemory;
                                        bArr18[i13] = (byte) (i22 & 255);
                                        int i58 = i13 + 2;
                                        bArr18[i13 + 1] = (byte) ((i22 >> 8) & 255);
                                        i13 += 3;
                                        bArr18[i58] = (byte) i16;
                                        break;
                                    }
                                }
                            }
                            i9 = i9;
                            i14 = i19;
                            i16 = b2;
                        } else {
                            i20 = i16 + 1;
                            if (i20 >= 255) {
                                for (i21 = i34; i21 < i37; i21++) {
                                    if (this.palitra[i21].color == i19) {
                                        if (i9 != 0) {
                                            byte[] bArr19 = this.dataMemory;
                                            int i59 = i13 + 1;
                                            bArr19[i13] = (byte) i21;
                                            i13 += 2;
                                            bArr19[i59] = (byte) i20;
                                            break;
                                        }
                                        byte[] bArr20 = this.dataMemory;
                                        bArr20[i13] = (byte) (i21 & 255);
                                        int i60 = i13 + 2;
                                        bArr20[i13 + 1] = (byte) ((i21 >> 8) & 255);
                                        i13 += 3;
                                        bArr20[i60] = (byte) i20;
                                        break;
                                    }
                                }
                                i16 = i34;
                            } else {
                                i9 = i9;
                                i16 = i20;
                            }
                        }
                        i15 = i56 + 3;
                        i9 = i9;
                        b4 = UByte.MAX_VALUE;
                    }
                    i17 = i9;
                    if (i16 > 0) {
                        for (i18 = i34; i18 < i37; i18++) {
                            if (this.palitra[i18].color == i14) {
                                if (i17 != 0) {
                                    byte[] bArr21 = this.dataMemory;
                                    int i61 = i13 + 1;
                                    bArr21[i13] = (byte) i18;
                                    i13 += 2;
                                    bArr21[i61] = (byte) i16;
                                    break;
                                    break;
                                }
                                byte[] bArr22 = this.dataMemory;
                                bArr22[i13] = (byte) (i18 & 255);
                                int i62 = i13 + 2;
                                bArr22[i13 + 1] = (byte) ((i18 >> 8) & 255);
                                i13 += 3;
                                bArr22[i62] = (byte) i16;
                                break;
                                break;
                            }
                        }
                    }
                    i45 = i13;
                    i47 = i52 + 1;
                    b7 = b2;
                    i48 = i17;
                    b8 = UByte.MAX_VALUE;
                    c = 18;
                } else {
                    if (readBmp(getResources().openRawResource(this.IMAGES[i47])) == 0) {
                        break;
                    }
                    byte[] bArr110 = this.PicMemory;
                    b2 = b7;
                    i4 = (bArr110[c] & b8) + ((bArr110[19] & b8) << 8);
                    i5 = (bArr110[22] & b8) + ((bArr110[23] & b8) << 8);
                    byte b16 = bArr110[10];
                    i7 = i34;
                    while (i6 >= 0) {
                        i25 = i5 - 1;
                        while (i25 >= 0) {
                            byte[] bArr111 = this.PicMemory;
                            int i410 = i47;
                            int i510 = (i25 * i4 * 3) + (i6 * 3) + ((i4 % 4) * i25) + (bArr111[10] & b8);
                            byte[] bArr112 = this.imageMemory;
                            bArr112[i7] = bArr111[i510 + 2];
                            int i511 = i7 + 2;
                            bArr112[i7 + 1] = bArr111[i510 + 1];
                            i7 += 3;
                            bArr112[i511] = bArr111[i510];
                            i25--;
                            i47 = i410;
                        }
                    }
                    int i512 = i47;
                    i8 = i34;
                    i9 = i8;
                    i10 = -1;
                    while (i8 < i7) {
                        int i513 = i8;
                        byte[] bArr113 = this.imageMemory;
                        i23 = (bArr113[i513] & b8) + ((bArr113[i513 + 1] & b8) << 8) + ((bArr113[i513 + 2] & b8) << 16);
                        if (i10 != i23) {
                            while (i24 < i37) {
                                if (this.palitra[i24].color == i23) {
                                    if (i24 > 255) {
                                        break;
                                    }
                                    i9 = b2;
                                    break;
                                }
                            }
                            if (i9 != 0) {
                                break;
                            } else {
                                i10 = i23;
                            }
                        }
                        i8 = i513 + 3;
                        b8 = UByte.MAX_VALUE;
                    }
                    iCalcCrc8 = 255;
                    while (i11 < i7) {
                        iCalcCrc8 = calcCrc8(this.imageMemory[i11] & 255, iCalcCrc8);
                    }
                    bArr = this.dataMemory;
                    i12 = i45 + 1;
                    bArr[i45] = i34;
                    if (i48 != 0) {
                        bArr[i12] = i34;
                        i12 = i45 + 2;
                    }
                    bArr[i12] = i34;
                    bArr[i12 + 1] = -51;
                    bArr[i12 + 2] = b2;
                    bArr[i12 + 3] = -70;
                    bArr[i12 + 4] = b2;
                    bArr[i12 + 5] = i34;
                    bArr[i12 + 6] = b2;
                    bArr[i12 + 7] = (byte) (i4 & 255);
                    bArr[i12 + 8] = b2;
                    bArr[i12 + 9] = (byte) ((i4 >> 8) & 255);
                    bArr[i12 + 10] = b2;
                    bArr[i12 + 11] = (byte) (i5 & 255);
                    bArr[i12 + 12] = b2;
                    bArr[i12 + 13] = (byte) ((i5 >> 8) & 255);
                    bArr[i12 + 14] = b2;
                    bArr[i12 + 15] = (byte) (i7 & 255);
                    bArr[i12 + 16] = b2;
                    bArr[i12 + 17] = (byte) ((i7 >> 8) & 255);
                    bArr[i12 + 18] = b2;
                    bArr[i12 + 19] = (byte) ((i7 >> 16) & 255);
                    bArr[i12 + 20] = b2;
                    bArr[i12 + 21] = (byte) (iCalcCrc8 & 255);
                    int i514 = i12 + 23;
                    bArr[i12 + 22] = b2;
                    if (i9 != 0) {
                        b3 = b13;
                    } else {
                        b3 = b2;
                    }
                    int i515 = i12 + 24;
                    bArr[i514] = b3;
                    i13 = i12 + 25;
                    bArr[i515] = i34;
                    byte[] bArr114 = this.imageMemory;
                    byte b17 = bArr114[i34];
                    b4 = UByte.MAX_VALUE;
                    i14 = (b17 & UByte.MAX_VALUE) + ((bArr114[b2] & UByte.MAX_VALUE) << 8) + ((bArr114[b13] & UByte.MAX_VALUE) << 16);
                    i15 = b;
                    i16 = b2;
                    while (i15 < i7) {
                        byte[] bArr115 = this.imageMemory;
                        int i516 = i15;
                        i19 = (bArr115[i15] & b4) + ((bArr115[i15 + 1] & b4) << 8) + ((bArr115[i516 + 2] & b4) << 16);
                        if (i14 != i19) {
                            if (i16 > 0) {
                                while (i22 < i37) {
                                    if (this.palitra[i22].color == i14) {
                                        if (i9 != 0) {
                                            byte[] bArr116 = this.dataMemory;
                                            int i517 = i13 + 1;
                                            bArr116[i13] = (byte) i22;
                                            i13 += 2;
                                            bArr116[i517] = (byte) i16;
                                            break;
                                        }
                                        byte[] bArr117 = this.dataMemory;
                                        bArr117[i13] = (byte) (i22 & 255);
                                        int i518 = i13 + 2;
                                        bArr117[i13 + 1] = (byte) ((i22 >> 8) & 255);
                                        i13 += 3;
                                        bArr117[i518] = (byte) i16;
                                        break;
                                    }
                                }
                            }
                            i9 = i9;
                            i14 = i19;
                            i16 = b2;
                        } else {
                            i20 = i16 + 1;
                            if (i20 >= 255) {
                                while (i21 < i37) {
                                    if (this.palitra[i21].color == i19) {
                                        if (i9 != 0) {
                                            byte[] bArr118 = this.dataMemory;
                                            int i519 = i13 + 1;
                                            bArr118[i13] = (byte) i21;
                                            i13 += 2;
                                            bArr118[i519] = (byte) i20;
                                            break;
                                        }
                                        byte[] bArr23 = this.dataMemory;
                                        bArr23[i13] = (byte) (i21 & 255);
                                        int i63 = i13 + 2;
                                        bArr23[i13 + 1] = (byte) ((i21 >> 8) & 255);
                                        i13 += 3;
                                        bArr23[i63] = (byte) i20;
                                        break;
                                    }
                                }
                                i16 = i34;
                            } else {
                                i9 = i9;
                                i16 = i20;
                            }
                        }
                        i15 = i516 + 3;
                        i9 = i9;
                        b4 = UByte.MAX_VALUE;
                    }
                    i17 = i9;
                    if (i16 > 0) {
                        while (i18 < i37) {
                            if (this.palitra[i18].color == i14) {
                                if (i17 != 0) {
                                    byte[] bArr24 = this.dataMemory;
                                    int i64 = i13 + 1;
                                    bArr24[i13] = (byte) i18;
                                    i13 += 2;
                                    bArr24[i64] = (byte) i16;
                                    break;
                                }
                                byte[] bArr25 = this.dataMemory;
                                bArr25[i13] = (byte) (i18 & 255);
                                int i65 = i13 + 2;
                                bArr25[i13 + 1] = (byte) ((i18 >> 8) & 255);
                                i13 += 3;
                                bArr25[i65] = (byte) i16;
                                break;
                            }
                        }
                    }
                    i45 = i13;
                    i47 = i512 + 1;
                    b7 = b2;
                    i48 = i17;
                    b8 = UByte.MAX_VALUE;
                    c = 18;
                }
            }
            byte b18 = b7;
            final float f = i45;
            final float f2 = i36;
            runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda12
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m613x663cf8a9(f2, f);
                }
            });
            runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m614x59cc7cea();
                }
            });
            bArr2[i34] = -57;
            bArr2[b18] = (byte) (i45 & 255);
            bArr2[b13] = (byte) ((i45 >> 8) & 255);
            bArr2[b] = (byte) ((i45 >> 16) & 255);
            bArr2[c2] = (byte) (i37 & 255);
            bArr2[5] = (byte) ((i37 >> 8) & 255);
            bArr2[6] = (byte) ((i37 >> 16) & 255);
            bArr2[7] = (byte) (i36 & 255);
            bArr2[i2] = (byte) ((i36 >> 8) & 255);
            bArr2[9] = (byte) ((i36 >> 16) & 255);
            for (int i66 = i34; i66 < 9; i66++) {
                bArr2[i66 + 10] = i34;
            }
            int i67 = i34;
            int iCalcCrc9 = 255;
            while (i67 < 18) {
                i67++;
                iCalcCrc9 = calcCrc8(bArr2[i67] & 255, iCalcCrc9);
            }
            bArr2[19] = (byte) (iCalcCrc9 & 255);
            Terminal.sendArray(bArr2, TAG);
            while (System.currentTimeMillis() - System.currentTimeMillis() < j) {
            }
            this.lastPacket = -1;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis2 < 30000 && this.lastPacket != 200) {
            }
            runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda14
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m615x4d5c012b();
                }
            });
            int i68 = i34;
            int iCalcCrc10 = 255;
            while (i68 < 18) {
                i68++;
                iCalcCrc10 = calcCrc8(bArr2[i68] & 255, iCalcCrc10);
            }
            this.needAddress = i34;
            int i69 = i * 2;
            while (this.needAddress >= 0) {
                int i70 = 0;
                while (true) {
                    int i71 = 15;
                    if (i70 < 15) {
                        int i72 = i2;
                        int i73 = 0;
                        while (i73 < i72) {
                            if (((this.bitmap[i70] >> i73) & 1) == 0) {
                                int i74 = this.needAddress + (((i70 * 8) + i73) * i71);
                                bArr2[0] = -59;
                                bArr2[b18] = (byte) (i74 & 255);
                                bArr2[b13] = (byte) ((i74 >> 8) & 255);
                                bArr2[b] = (byte) ((i74 >> 16) & 255);
                                for (int i75 = 0; i75 < i71; i75++) {
                                    int i76 = i74 + i75;
                                    if (i76 >= i45) {
                                        bArr2[i75 + 4] = -1;
                                    } else {
                                        bArr2[i75 + 4] = this.dataMemory[i76];
                                    }
                                }
                                int i77 = 0;
                                int iCalcCrc11 = 255;
                                while (i77 < 18) {
                                    i77++;
                                    iCalcCrc11 = calcCrc8(bArr2[i77] & 255, iCalcCrc11);
                                }
                                bArr2[19] = (byte) (iCalcCrc11 & 255);
                                int i78 = i74 + 15;
                                Terminal.sendArray(bArr2, TAG);
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                while (true) {
                                    long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                    i3 = i45;
                                    if (jCurrentTimeMillis4 >= i && jCurrentTimeMillis4 >= i69) {
                                        break;
                                    } else {
                                        i45 = i3;
                                    }
                                }
                                if (i3 > 0) {
                                    this.updateProgress = (i78 * 100) / i3;
                                }
                            } else {
                                i3 = i45;
                            }
                            i73++;
                            i45 = i3;
                            i71 = 15;
                        }
                        i70++;
                        i2 = i72;
                    }
                }
            }
            bArr2[0] = b;
            bArr2[b18] = -86;
            bArr2[b13] = 0;
            bArr2[b] = 0;
            bArr2[c2] = 0;
            Terminal.sendArray(bArr2, TAG);
            z2 = b18;
        } else {
            z2 = 1;
        }
        enableMainButtons(z2);
    }

    /* JADX INFO: renamed from: lambda$downloadImagesWithCompression$10$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m608xa46f6364() {
        this.text_updateInfo2.setText("enter to bootloader");
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesWithCompression$11$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m609x97fee7a5() {
        this.text_updateInfo3.setText("version bootloader: " + this.versionBootloader);
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesWithCompression$12$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m610x8b8e6be6() {
        this.text_updateInfo2.setText("compression, create palitra data");
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesWithCompression$13$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m611x7f1df027() {
        this.text_updateInfo2.setText("compression, bubble sorter");
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesWithCompression$14$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m612x72ad7468() {
        this.text_updateInfo2.setText("compression, zip images");
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesWithCompression$15$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m613x663cf8a9(float f, float f2) {
        this.text_updateInfo2.setText("compression:" + (f / f2) + ", length:" + f2);
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesWithCompression$16$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m614x59cc7cea() {
        this.text_updateInfo2.setText("clear memory");
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesWithCompression$17$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m615x4d5c012b() {
        this.text_updateInfo2.setText("upload images with compression");
        this.updateProgress = 0;
    }

    public void setBroadcast() {
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity.3
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    int[] intArray = extras.getIntArray(Intents.INTENT_RX_UPDATE_ARRAY);
                    if (intArray != null) {
                        if (intArray[0] == 165) {
                            Log.i(CheckUpdateActivity.TAG, "Receive packet group: 0xA5");
                            CheckUpdateActivity.this.isPacketOk = true;
                            CheckUpdateActivity.this.sendByte(intArray[1] + (intArray[2] << 8) + (intArray[3] << 16), intArray[4] + (intArray[5] << 8));
                        }
                        if (intArray[0] == 168) {
                            Log.i(CheckUpdateActivity.TAG, "Receive packet group: 0xA8");
                            CheckUpdateActivity.this.isPacketOk = true;
                            CheckUpdateActivity.this.viewUpdateInfo(intArray);
                        }
                        if (intArray[0] == 200) {
                            CheckUpdateActivity.this.isPacketOk = true;
                            CheckUpdateActivity.this.lastPacket = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
                            CheckUpdateActivity.this.needAddress = intArray[1] + (intArray[2] << 8) + (intArray[3] << 16);
                            if (CheckUpdateActivity.this.needAddress == 16777215) {
                                CheckUpdateActivity.this.needAddress = -1;
                            }
                            for (int i = 0; i < 15; i++) {
                                CheckUpdateActivity.this.bitmap[i] = intArray[i + 4];
                            }
                        }
                        CheckUpdateActivity.this.timePacketRead = System.currentTimeMillis();
                    }
                    if (extras.getBoolean(Intents.INTENT_RX_UPDATE_CONNECTED)) {
                        TextView textView = CheckUpdateActivity.this.text_updateInfo3;
                    } else {
                        TextView textView2 = CheckUpdateActivity.this.text_updateInfo3;
                    }
                    String string = extras.getString("firmware_json", null);
                    if (string != null) {
                        try {
                            JSONObject jSONObject = new JSONObject(string);
                            String string2 = jSONObject.getString("name");
                            String string3 = jSONObject.getString("addr");
                            String string4 = jSONObject.getString("len");
                            String string5 = jSONObject.getString("data");
                            if (string2.equals(CheckUpdateActivity.this.serverName)) {
                                CheckUpdateActivity.this.serverLine = Integer.parseInt(string3);
                                CheckUpdateActivity.this.serverQuantity = Integer.parseInt(string4);
                                CheckUpdateActivity.this.serverData = string5;
                                CheckUpdateActivity.this.serverResult = 1;
                            } else {
                                CheckUpdateActivity.this.serverResult = 0;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    CheckUpdateActivity.this.versionModem = extras.getString(Intents.INTENT_VERSION_MODEM);
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter(BROADCAST_ACTION);
        if (Build.VERSION.SDK_INT >= 34) {
            registerReceiver(this.br, intentFilter, 2);
        } else {
            registerReceiver(this.br, intentFilter);
        }
    }

    public void downloadFirmware(final int i, final boolean z, int i2) {
        if (this.text_updateInfo2 == null || this.seek_updateInfo == null) {
            return;
        }
        new Thread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda54
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m558x50297569(i, z);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$downloadFirmware$23$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m558x50297569(int i, boolean z) {
        byte[] bArr = new byte[20];
        enableMainButtons(false);
        this.isPacketOk = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (System.currentTimeMillis() - jCurrentTimeMillis < 3000 && !this.isPacketOk) {
        }
        if (!this.isPacketOk) {
            runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda57
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m554x87258b10();
                }
            });
            int i2 = this.typeDevice;
            if (i2 == 2 || i2 == 4) {
                Terminal.setCommandBoot();
            } else {
                bArr[0] = 3;
                bArr[1] = -91;
                bArr[2] = 0;
                bArr[3] = 0;
                bArr[4] = 0;
                Terminal.sendArray(bArr, TAG);
            }
        }
        if (i != 0) {
            while (System.currentTimeMillis() - System.currentTimeMillis() < 1000) {
            }
            if (!this.isPacketOk) {
                Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                intent.putExtra(Intents.INTENT_START_SCAN, true);
                sendBroadcast(intent);
                while (System.currentTimeMillis() - System.currentTimeMillis() < 2000) {
                }
                sendBroadcast(intent);
                while (System.currentTimeMillis() - System.currentTimeMillis() < 3000) {
                }
                sendBroadcast(intent);
                this.isPacketOk = false;
                runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda58
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m555x757ae8a6();
                    }
                });
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                while (System.currentTimeMillis() - jCurrentTimeMillis2 < 30000 && !this.isPacketOk && isAction) {
                }
            }
            if (this.isPacketOk) {
                runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda59
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m556x690a6ce7();
                    }
                });
                int i3 = this.versionBootloaderB;
                int i4 = this.versionBootloaderA;
                if ((i4 == 13 || i4 == 14 || i4 == 15) && i3 >= 3) {
                    downloadFirmwareCompression(i, z, 1);
                } else if (i4 == 4 && i3 >= 3) {
                    downloadFirmwareNationsCompression(i, z, 1);
                } else if (i4 == 1 && i3 == 2) {
                    downloadFirmwareCompression(i, z, 4);
                } else if (i4 == 13 || i4 == 14 || i4 == 15) {
                    downloadFirmwareSimple(i, z, 1);
                } else {
                    downloadFirmwareSimple(i, z, 7);
                }
            }
            if (!this.isPacketOk) {
                runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda60
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m557x5c99f128();
                    }
                });
            }
        }
        Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent2.putExtra(Intents.INTENT_START_CONNECTED, true);
        sendBroadcast(intent2);
        enableMainButtons(true);
    }

    /* JADX INFO: renamed from: lambda$downloadFirmware$19$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m554x87258b10() {
        this.text_updateInfo2.setText(getString(R.string.update_enter_to_bootloader));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmware$20$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m555x757ae8a6() {
        this.text_updateInfo2.setText(getString(R.string.update_waiting_bootloader));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmware$21$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m556x690a6ce7() {
        this.text_updateInfo3.setText(this.versionBootloader);
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmware$22$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m557x5c99f128() {
        this.text_updateInfo2.setText(getString(R.string.update_no_connection));
        this.updateProgress = 0;
    }

    /* JADX WARN: Code duplicated, block: B:281:0x0549  */
    /* JADX WARN: Multi-variable type inference failed */
    public void downloadFirmwareSimple(int i, boolean z, int i2) {
        boolean z2;
        long j;
        char c;
        int i3;
        byte b;
        byte b2;
        long j2;
        byte b3;
        int i4;
        byte[] bArr = new byte[20];
        char c2 = 1;
        if (i != 0) {
            runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda11
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m586x81bbde18();
                }
            });
            readBin(getResources().openRawResource(i));
            if (z) {
                calcCrc(this.listFirmwares.get(this.positionListFirmwares).startAddrCrc, this.listFirmwares.get(this.positionListFirmwares).endAddrCrc);
                if (this.listFirmwares.get(this.positionListFirmwares).isAddInfo) {
                    addInfo();
                }
            }
            if (this.startAddr < 0) {
                runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda63
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m587x754b6259();
                    }
                });
                return;
            }
            int i5 = this.versionBootloaderB;
            int i6 = this.versionBootloaderA;
            int i7 = 16;
            int i8 = 2;
            byte b4 = 3;
            byte b5 = 0;
            if (i6 != 1 || i5 != 0) {
                runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda64
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m588x68dae69a();
                    }
                });
                byte b6 = (i6 == 1 && i5 == 1) ? (byte) 10 : (byte) -89;
                bArr[0] = b6;
                int i9 = this.endAddr;
                int i10 = this.startAddr;
                bArr[1] = (byte) ((i9 - i10) & 255);
                bArr[2] = (byte) (((i9 - i10) >> 8) & 255);
                bArr[3] = (byte) (((i9 - i10) >> 16) & 255);
                Terminal.sendArray(bArr, TAG);
                while (System.currentTimeMillis() - System.currentTimeMillis() < 1000) {
                }
                this.lastPacket = -1;
                Terminal.sendArray(bArr, TAG);
                long jCurrentTimeMillis = System.currentTimeMillis();
                while (System.currentTimeMillis() - jCurrentTimeMillis < 3000 && this.lastPacket != b6) {
                }
                if (this.lastPacket != b6) {
                    Terminal.sendArray(bArr, TAG);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                while (System.currentTimeMillis() - jCurrentTimeMillis2 < 100 && Terminal.service.socket.writePending && this.lastPacket != b6) {
                }
                if (this.lastPacket != b6) {
                    Terminal.sendArray(bArr, TAG);
                }
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                while (System.currentTimeMillis() - jCurrentTimeMillis3 < 1000 && Terminal.service.socket.writePending && this.lastPacket != b6) {
                }
                long jCurrentTimeMillis4 = System.currentTimeMillis();
                do {
                    if (System.currentTimeMillis() - jCurrentTimeMillis4 >= 30000) {
                        j = 2000;
                        break;
                    } else {
                        if (this.lastPacket == b6) {
                            j = 2000;
                            if (Terminal.connected == Terminal.Connected.True) {
                                break;
                            } else {
                                break;
                            }
                        }
                        j = 2000;
                    }
                } while (isAction);
                while (System.currentTimeMillis() - System.currentTimeMillis() < 1000) {
                }
                Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
                intent.putExtra(Intents.INTENT_START_SCAN, true);
                sendBroadcast(intent);
                while (System.currentTimeMillis() - System.currentTimeMillis() < j) {
                }
                sendBroadcast(intent);
                while (System.currentTimeMillis() - System.currentTimeMillis() < 3000) {
                }
                sendBroadcast(intent);
                this.isPacketOk = false;
                runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda65
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m589x5c6a6adb();
                    }
                });
                long jCurrentTimeMillis5 = System.currentTimeMillis();
                while (System.currentTimeMillis() - jCurrentTimeMillis5 < 30000 && !this.isPacketOk && isAction) {
                }
                if (this.isPacketOk) {
                    this.lastPacket = 167;
                }
            } else {
                this.lastPacket = 167;
                j = 2000;
            }
            if (this.lastPacket == 167 && isAction) {
                int i11 = this.typeFirmwareDevice;
                if (i11 < 0) {
                    runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda66
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m590x4ff9ef1c();
                        }
                    });
                    z2 = 1;
                } else {
                    if (i11 == 0 && z) {
                        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m591x4389735d();
                            }
                        });
                    } else {
                        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m592x31ded0f3();
                            }
                        });
                    }
                    this.needAddress = -1;
                    int i12 = 50;
                    if (this.versionBootloader.equals("1.0") || this.versionBootloader.equals("1.1")) {
                        c = 1;
                        i3 = 2;
                        b = 3;
                        b2 = 0;
                        j2 = DragonflyTimersSender.SEND_DELAY_MS;
                        int i13 = i2 * 4;
                        int i14 = 0;
                        int i15 = 0;
                        boolean z3 = false;
                        int i16 = 0;
                        int i17 = i2;
                        while (i14 < this.endAddr - this.startAddr) {
                            bArr[0] = ByteCompanionObject.MIN_VALUE;
                            bArr[1] = (byte) (i14 & 255);
                            bArr[2] = (byte) ((i14 >> 8) & 255);
                            bArr[3] = (byte) ((i14 >> 16) & 255);
                            int i18 = 0;
                            for (int i19 = 0; i19 < i7; i19++) {
                                byte b7 = this.PicMemory[this.startAddr + i14 + i19];
                                bArr[i19 + 4] = b7;
                                i18 += b7;
                            }
                            bArr[0] = (byte) (bArr[0] | ((byte) (i18 & 127)));
                            i15++;
                            if (i15 >= this.listFirmwares.get(this.positionListFirmwares).counter) {
                                i14 += 16;
                                i15 = 0;
                            }
                            Terminal.sendArray(bArr, TAG);
                            long jCurrentTimeMillis6 = System.currentTimeMillis();
                            while (true) {
                                long jCurrentTimeMillis7 = System.currentTimeMillis() - jCurrentTimeMillis6;
                                if (jCurrentTimeMillis7 >= i17 && (jCurrentTimeMillis7 >= i13 || Terminal.service == null || Terminal.service.socket == null || !Terminal.service.socket.writePending)) {
                                    break;
                                }
                            }
                            if (z3 && i14 - this.needAddress < 1024) {
                                this.needAddress = -1;
                            }
                            this.updateProgress = (i14 * 100) / (this.endAddr - this.startAddr);
                            int i20 = this.needAddress;
                            if (i20 != -1) {
                                this.needAddress = -1;
                                i16++;
                                i14 = i20;
                                if (i16 > 50) {
                                    i17 = 50;
                                    i13 = 50;
                                    i15 = 0;
                                    z3 = true;
                                } else {
                                    i15 = 0;
                                }
                            }
                            if (!isAction) {
                                break;
                            } else {
                                i7 = 16;
                            }
                        }
                    } else {
                        int i21 = i2 * 2;
                        int i22 = i2;
                        int i23 = i21;
                        int i24 = 0;
                        int i25 = 0;
                        int i26 = 0;
                        char c3 = 0;
                        int i27 = 0;
                        while (true) {
                            if (i24 >= i12) {
                                c = c2;
                                i3 = i8;
                                b = b4;
                                b2 = b5;
                                j2 = DragonflyTimersSender.SEND_DELAY_MS;
                                break;
                            }
                            b = b4;
                            int i28 = i22;
                            int i29 = i23;
                            j2 = DragonflyTimersSender.SEND_DELAY_MS;
                            while (true) {
                                b2 = b5;
                                if (i25 >= this.endAddr - this.startAddr) {
                                    c = c2;
                                    i3 = i8;
                                    break;
                                }
                                bArr[b2] = -91;
                                bArr[c2] = (byte) (i25 & 255);
                                bArr[i8] = (byte) ((i25 >> 8) & 255);
                                bArr[b] = (byte) ((i25 >> 16) & 255);
                                c = c2;
                                int i30 = b2;
                                int i31 = i30;
                                while (i30 < 15) {
                                    byte b8 = this.PicMemory[this.startAddr + i25 + i30];
                                    bArr[i30 + 4] = b8;
                                    i31 += b8;
                                    i30++;
                                    i8 = i8;
                                }
                                i3 = i8;
                                bArr[19] = (byte) (i31 & 255);
                                int i32 = i26 + 1;
                                if (i32 >= this.listFirmwares.get(this.positionListFirmwares).counter) {
                                    i25 += 15;
                                    i4 = b2;
                                } else {
                                    i4 = i32;
                                }
                                int i33 = i25;
                                Terminal.sendArray(bArr, TAG);
                                long jCurrentTimeMillis8 = System.currentTimeMillis();
                                while (true) {
                                    long jCurrentTimeMillis9 = System.currentTimeMillis() - jCurrentTimeMillis8;
                                    if (jCurrentTimeMillis9 >= i28 && (jCurrentTimeMillis9 >= i29 || !Terminal.service.socket.writePending)) {
                                        break;
                                    }
                                }
                                if (c3 != 0 && i33 - this.needAddress < 1024) {
                                    this.needAddress = -1;
                                }
                                this.updateProgress = (i33 * 100) / (this.endAddr - this.startAddr);
                                i25 = this.needAddress;
                                if (i25 != -1) {
                                    this.needAddress = -1;
                                    int i34 = i27 + 1;
                                    if (i34 > 500) {
                                        i27 = i34;
                                        i29 = i2 * 3;
                                        i26 = b2;
                                        c3 = c;
                                        i28 = i21;
                                    } else {
                                        i27 = i34;
                                        i26 = b2;
                                    }
                                } else {
                                    i25 = i33;
                                    i26 = i4;
                                }
                                if (!isAction) {
                                    break;
                                }
                                b5 = b2;
                                c2 = c;
                                i8 = i3;
                            }
                            this.needAddress = -2;
                            long jCurrentTimeMillis10 = System.currentTimeMillis();
                            while (System.currentTimeMillis() - jCurrentTimeMillis10 < DragonflyTimersSender.SEND_DELAY_MS && this.needAddress == -2 && isAction) {
                            }
                            int i35 = this.needAddress;
                            if (i35 == -1) {
                                break;
                            }
                            if (i25 >= 0) {
                                i25 = i35;
                            }
                            i24++;
                            b4 = b;
                            i22 = i28;
                            i23 = i29;
                            b5 = b2;
                            c2 = c;
                            i8 = i3;
                            i12 = 50;
                        }
                    }
                    boolean z4 = isAction;
                    if (z4 && !(this.typeFirmwareDevice == 0 && z)) {
                        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda3
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m593x256e5534();
                            }
                        });
                        int i36 = this.typeDevice;
                        int i37 = i3;
                        if (i36 == i37 || i36 == 4) {
                            bArr[b2] = b;
                            bArr[c] = -86;
                            bArr[2] = b2;
                            bArr[b] = b2;
                            bArr[4] = b2;
                            for (int i38 = b2; i38 < 5; i38++) {
                                Terminal.sendArray(bArr, TAG);
                                while (System.currentTimeMillis() - System.currentTimeMillis() < 50) {
                                }
                            }
                            this.isCrcOk = c;
                            this.isPacketOk = b2;
                            long jCurrentTimeMillis11 = System.currentTimeMillis();
                            while (System.currentTimeMillis() - jCurrentTimeMillis11 < j2 && (System.currentTimeMillis() - jCurrentTimeMillis11 <= j || (!this.isPacketOk && isAction))) {
                            }
                            if (this.isPacketOk && isAction) {
                                if (this.isCrcOk) {
                                    runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda4
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.m594x18fdd975();
                                        }
                                    });
                                } else {
                                    runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda5
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.m595xc8d5db6();
                                        }
                                    });
                                }
                            }
                        } else {
                            bArr[b2] = b;
                            bArr[c] = -86;
                            bArr[i37] = b2;
                            bArr[b] = b2;
                            bArr[4] = b2;
                            for (int i39 = b2; i39 < 5; i39++) {
                                Terminal.sendArray(bArr, TAG);
                                while (System.currentTimeMillis() - System.currentTimeMillis() < 50) {
                                }
                            }
                            z2 = c;
                        }
                    } else if (z4) {
                        bArr[0] = -88;
                        Terminal.sendArray(bArr, TAG);
                        this.isPacketOk = false;
                        long jCurrentTimeMillis12 = System.currentTimeMillis();
                        while (System.currentTimeMillis() - jCurrentTimeMillis12 < j2 && !this.isPacketOk && isAction) {
                        }
                        if (this.isPacketOk && isAction) {
                            if (this.isDownloadFalse) {
                                runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda22
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m596x1ce1f7();
                                    }
                                });
                            } else {
                                runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda33
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m597xf3ac6638();
                                    }
                                });
                                bArr[0] = -90;
                                Terminal.sendArray(bArr, TAG);
                                this.isPacketOk = false;
                                long jCurrentTimeMillis13 = System.currentTimeMillis();
                                while (System.currentTimeMillis() - jCurrentTimeMillis13 < 5000 && (System.currentTimeMillis() - jCurrentTimeMillis13 <= j || (!this.isPacketOk && isAction))) {
                                }
                                bArr[0] = -88;
                                Terminal.sendArray(bArr, TAG);
                                this.isPacketOk = false;
                                this.updateProgress = 100;
                                long jCurrentTimeMillis14 = System.currentTimeMillis();
                                while (System.currentTimeMillis() - jCurrentTimeMillis14 < j2 && (System.currentTimeMillis() - jCurrentTimeMillis14 <= j || (!this.isPacketOk && isAction))) {
                                }
                                if (this.isPacketOk && isAction) {
                                    if (this.isCrcOk) {
                                        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda44
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                this.f$0.m598xe73bea79();
                                            }
                                        });
                                        b3 = 0;
                                        bArr[0] = b;
                                    } else {
                                        b3 = 0;
                                        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda55
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                this.f$0.m599xdacb6eba();
                                            }
                                        });
                                        bArr[0] = 5;
                                    }
                                    bArr[1] = -86;
                                    bArr[2] = b3;
                                    bArr[b] = b3;
                                    bArr[4] = b3;
                                    Terminal.sendArray(bArr, TAG);
                                }
                            }
                        }
                    }
                    z2 = 1;
                }
            } else {
                z2 = 1;
            }
        } else {
            z2 = 1;
        }
        enableMainButtons(z2);
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$24$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m586x81bbde18() {
        this.text_updateInfo2.setText(getString(R.string.update_open_bin));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$25$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m587x754b6259() {
        this.text_updateInfo2.setText(getString(R.string.update_not_open_bin));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$26$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m588x68dae69a() {
        this.text_updateInfo2.setText(getString(R.string.update_clear_memory));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$27$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m589x5c6a6adb() {
        this.text_updateInfo2.setText(getString(R.string.update_waiting_bootloader));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$28$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m590x4ff9ef1c() {
        this.text_updateInfo2.setText(getString(R.string.update_no_access));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$29$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m591x4389735d() {
        this.text_updateInfo2.setText(getString(R.string.update_download_firmware) + this.version[0] + "." + this.version[1] + "." + this.version[2] + "." + this.version[3]);
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$30$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m592x31ded0f3() {
        this.text_updateInfo2.setText(getString(R.string.update_storage_firmware) + this.version[0] + "." + this.version[1] + "." + this.version[2] + "." + this.version[3]);
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$31$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m593x256e5534() {
        this.text_updateInfo2.setText(getString(R.string.update_is_stored));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$32$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m594x18fdd975() {
        this.text_updateInfo2.setText(getString(R.string.update_upgraded));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$33$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m595xc8d5db6() {
        this.text_updateInfo2.setText(getString(R.string.update_bad_crc));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$34$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m596x1ce1f7() {
        this.text_updateInfo2.setText(getString(R.string.update_error_download));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$35$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m597xf3ac6638() {
        this.text_updateInfo2.setText(getString(R.string.update_write_to_memory));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$36$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m598xe73bea79() {
        this.text_updateInfo2.setText(getString(R.string.update_upgraded));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$37$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m599xdacb6eba() {
        this.text_updateInfo2.setText(getString(R.string.update_bad_crc));
    }

    public void downloadFirmwareCompression(int i, boolean z, int i2) {
        int i3;
        int i4;
        byte[] bArr = new byte[20];
        if (i != 0) {
            runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda38
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m559x42c99547();
                }
            });
            readBin(getResources().openRawResource(i));
            if (z) {
                calcCrc(this.listFirmwares.get(this.positionListFirmwares).startAddrCrc, this.listFirmwares.get(this.positionListFirmwares).endAddrCrc);
                if (this.listFirmwares.get(this.positionListFirmwares).isAddInfo) {
                    addInfo();
                }
            }
            if (this.startAddr < 0) {
                runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda42
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m560x36591988();
                    }
                });
                return;
            }
            runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda43
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m561x24ae771e();
                }
            });
            int i5 = 0;
            bArr[0] = -41;
            int i6 = this.endAddr;
            int i7 = this.startAddr;
            int i8 = 255;
            bArr[1] = (byte) ((i6 - i7) & 255);
            int i9 = 8;
            bArr[2] = (byte) (((i6 - i7) >> 8) & 255);
            byte b = (byte) (((i6 - i7) >> 16) & 255);
            byte b2 = 3;
            bArr[3] = b;
            Terminal.sendArray(bArr, TAG);
            while (System.currentTimeMillis() - System.currentTimeMillis() < 1000) {
            }
            byte b3 = -1;
            this.lastPacket = -1;
            Terminal.sendArray(bArr, TAG);
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis < 3000 && this.lastPacket != 200) {
            }
            if (this.lastPacket != 200) {
                Terminal.sendArray(bArr, TAG);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis2 < 100 && Terminal.service.socket.writePending && this.lastPacket != 200) {
            }
            if (this.lastPacket != 200) {
                Terminal.sendArray(bArr, TAG);
            }
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis3 < 1000 && Terminal.service.socket.writePending && this.lastPacket != 200) {
            }
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis4 < 6000 && this.lastPacket != 200 && isAction) {
            }
            this.lastPacket = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
            if (isAction) {
                int i10 = this.typeFirmwareDevice;
                if (i10 < 0) {
                    runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda45
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m562x183dfb5f();
                        }
                    });
                } else {
                    if (i10 == 0 && z) {
                        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda46
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m563xbcd7fa0();
                            }
                        });
                    } else {
                        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda47
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m564xff5d03e1();
                            }
                        });
                    }
                    this.needAddress = 0;
                    int i11 = i2 * 2;
                    int i12 = this.endAddr - this.startAddr;
                    while (this.needAddress >= 0) {
                        int i13 = i5;
                        int i14 = i13;
                        byte b4 = b2;
                        while (true) {
                            int i15 = 15;
                            if (i13 >= 15) {
                                break;
                            }
                            byte b5 = b3;
                            int i16 = i5;
                            while (i16 < i9) {
                                if (((this.bitmap[i13] >> i16) & 1) == 0) {
                                    int i17 = this.needAddress + (((i13 * 8) + i16) * 15);
                                    bArr[i5] = -43;
                                    bArr[1] = (byte) (i17 & 255);
                                    bArr[2] = (byte) ((i17 >> 8) & i8);
                                    bArr[b4] = (byte) ((i17 >> 16) & i8);
                                    int i18 = i5;
                                    while (i18 < i15) {
                                        if (i17 + i18 >= i12) {
                                            bArr[i18 + 4] = b5;
                                        } else {
                                            bArr[i18 + 4] = this.PicMemory[this.startAddr + i17 + i18];
                                        }
                                        i18++;
                                        i5 = i5;
                                        i15 = 15;
                                    }
                                    i3 = i5;
                                    int iCalcCrc8 = i8;
                                    while (i5 < 18) {
                                        i5++;
                                        iCalcCrc8 = calcCrc8(bArr[i5] & i8, iCalcCrc8);
                                    }
                                    bArr[19] = (byte) (iCalcCrc8 & 255);
                                    int i19 = i17 + 15;
                                    Terminal.sendArray(bArr, TAG);
                                    long jCurrentTimeMillis5 = System.currentTimeMillis();
                                    while (true) {
                                        long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis5;
                                        i4 = i19;
                                        if (jCurrentTimeMillis6 >= i2 && jCurrentTimeMillis6 >= i11) {
                                            break;
                                        } else {
                                            i19 = i4;
                                        }
                                    }
                                    this.updateProgress = (i4 * 100) / i12;
                                    i14 = 1;
                                } else {
                                    i3 = i5;
                                }
                                i16++;
                                i5 = i3;
                                i15 = 15;
                                i8 = 255;
                                i9 = 8;
                            }
                            i13++;
                            b3 = b5;
                            i8 = 255;
                            i9 = 8;
                        }
                        int i20 = i5;
                        byte b6 = b3;
                        if (i14 == 0) {
                            Terminal.sendArray(bArr, TAG);
                            while (System.currentTimeMillis() - System.currentTimeMillis() < 50) {
                            }
                        }
                        b2 = b4;
                        b3 = b6;
                        i5 = i20;
                        i8 = 255;
                        i9 = 8;
                    }
                    byte b7 = i5;
                    byte b8 = b2;
                    Log.i(TAG, "Send data complete, needAddress:" + this.needAddress + ", typeFirmwareDevice:" + this.typeFirmwareDevice);
                    boolean z2 = isAction;
                    if (z2 && !(this.typeFirmwareDevice == 0 && z)) {
                        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda48
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m565xf2ec8822();
                            }
                        });
                        int i21 = this.typeDevice;
                        if (i21 == 2 || i21 == 4) {
                            bArr[b7] = b8;
                            bArr[1] = -86;
                            bArr[2] = b7;
                            bArr[b8] = b7;
                            bArr[4] = b7;
                            for (int i22 = b7; i22 < 5; i22++) {
                                Terminal.sendArray(bArr, TAG);
                                while (System.currentTimeMillis() - System.currentTimeMillis() < 50) {
                                }
                            }
                            this.isCrcOk = true;
                            this.isPacketOk = b7;
                            long jCurrentTimeMillis7 = System.currentTimeMillis();
                            while (System.currentTimeMillis() - jCurrentTimeMillis7 < DragonflyTimersSender.SEND_DELAY_MS && (System.currentTimeMillis() - jCurrentTimeMillis7 <= 2000 || (!this.isPacketOk && isAction))) {
                            }
                            if (this.isPacketOk && isAction) {
                                if (this.isCrcOk) {
                                    runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda49
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.m566xe67c0c63();
                                        }
                                    });
                                } else {
                                    runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda50
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.m567xda0b90a4();
                                        }
                                    });
                                }
                            }
                        } else {
                            bArr[b7] = b8;
                            bArr[1] = -86;
                            bArr[2] = b7;
                            bArr[b8] = b7;
                            bArr[4] = b7;
                            for (int i23 = b7; i23 < 5; i23++) {
                                Terminal.sendArray(bArr, TAG);
                                while (System.currentTimeMillis() - System.currentTimeMillis() < 50) {
                                }
                            }
                        }
                    } else if (z2) {
                        bArr[0] = -88;
                        Terminal.sendArray(bArr, TAG);
                        this.isPacketOk = false;
                        long jCurrentTimeMillis8 = System.currentTimeMillis();
                        while (System.currentTimeMillis() - jCurrentTimeMillis8 < DragonflyTimersSender.SEND_DELAY_MS && !this.isPacketOk && isAction) {
                        }
                        this.isPacketOk = true;
                        if (isAction) {
                            if (this.isDownloadFalse) {
                                runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda51
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m568xcd9b14e5();
                                    }
                                });
                            } else {
                                runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda39
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m569xc12a9926();
                                    }
                                });
                                bArr[0] = -90;
                                bArr[1] = -90;
                                Terminal.sendArray(bArr, TAG);
                                this.isPacketOk = false;
                                long jCurrentTimeMillis9 = System.currentTimeMillis();
                                while (System.currentTimeMillis() - jCurrentTimeMillis9 < 5000 && (System.currentTimeMillis() - jCurrentTimeMillis9 <= 2000 || (!this.isPacketOk && isAction))) {
                                }
                                bArr[0] = -88;
                                Terminal.sendArray(bArr, TAG);
                                this.isPacketOk = false;
                                this.updateProgress = 100;
                                long jCurrentTimeMillis10 = System.currentTimeMillis();
                                while (System.currentTimeMillis() - jCurrentTimeMillis10 < DragonflyTimersSender.SEND_DELAY_MS && (System.currentTimeMillis() - jCurrentTimeMillis10 <= 2000 || (!this.isPacketOk && isAction))) {
                                }
                                this.isPacketOk = true;
                                this.isCrcOk = true;
                                if (isAction) {
                                    runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda40
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.m570xb4ba1d67();
                                        }
                                    });
                                }
                                bArr[0] = b8;
                                bArr[1] = -86;
                                bArr[2] = 0;
                                bArr[b8] = 0;
                                bArr[4] = 0;
                                Terminal.sendArray(bArr, TAG);
                                while (System.currentTimeMillis() - System.currentTimeMillis() < 100) {
                                }
                                Terminal.sendArray(bArr, TAG);
                                while (System.currentTimeMillis() - System.currentTimeMillis() < 100) {
                                }
                                Terminal.sendArray(bArr, TAG);
                                while (System.currentTimeMillis() - System.currentTimeMillis() < 100) {
                                }
                            }
                        }
                    }
                }
            }
        }
        enableMainButtons(true);
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$38$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m559x42c99547() {
        this.text_updateInfo2.setText(getString(R.string.update_open_bin));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$39$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m560x36591988() {
        this.text_updateInfo2.setText(getString(R.string.update_not_open_bin));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$40$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m561x24ae771e() {
        this.text_updateInfo2.setText(getString(R.string.update_clear_memory));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$41$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m562x183dfb5f() {
        this.text_updateInfo2.setText(getString(R.string.update_no_access));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$42$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m563xbcd7fa0() {
        this.text_updateInfo2.setText(getString(R.string.update_download_firmware) + this.version[0] + "." + this.version[1] + "." + this.version[2] + "." + this.version[3]);
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$43$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m564xff5d03e1() {
        this.text_updateInfo2.setText(getString(R.string.update_storage_firmware) + this.version[0] + "." + this.version[1] + "." + this.version[2] + "." + this.version[3]);
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$44$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m565xf2ec8822() {
        this.text_updateInfo2.setText(getString(R.string.update_is_stored));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$45$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m566xe67c0c63() {
        this.text_updateInfo2.setText(getString(R.string.update_upgraded));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$46$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m567xda0b90a4() {
        this.text_updateInfo2.setText(getString(R.string.update_bad_crc));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$47$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m568xcd9b14e5() {
        this.text_updateInfo2.setText(getString(R.string.update_error_download));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$48$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m569xc12a9926() {
        this.text_updateInfo2.setText(getString(R.string.update_write_to_memory));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$49$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m570xb4ba1d67() {
        this.text_updateInfo2.setText(getString(R.string.update_upgraded));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$50$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m571xa30f7afd() {
        this.text_updateInfo2.setText(getString(R.string.update_bad_crc));
    }

    /* JADX WARN: Code duplicated, block: B:202:0x044a  */
    /* JADX WARN: Multi-variable type inference failed */
    public void downloadFirmwareNationsCompression(int i, boolean z, int i2) {
        boolean z2;
        byte b;
        int i3;
        int i4;
        int i5;
        byte[] bArr = new byte[42];
        int i6 = 1;
        if (i != 0) {
            runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda19
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m572xe2ca47ea();
                }
            });
            readBin(getResources().openRawResource(i));
            if (z) {
                calcCrc(this.listFirmwares.get(this.positionListFirmwares).startAddrCrc, this.listFirmwares.get(this.positionListFirmwares).endAddrCrc);
                if (this.listFirmwares.get(this.positionListFirmwares).isAddInfo) {
                    addInfo();
                }
            }
            if (this.startAddr < 0) {
                runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda24
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m573xd659cc2b();
                    }
                });
                return;
            }
            runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda25
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m574xc9e9506c();
                }
            });
            int i7 = 0;
            bArr[0] = -41;
            int i8 = this.endAddr;
            int i9 = this.startAddr;
            int i10 = 255;
            bArr[1] = (byte) ((i8 - i9) & 255);
            int i11 = 8;
            bArr[2] = (byte) (((i8 - i9) >> 8) & 255);
            byte b2 = (byte) (((i8 - i9) >> 16) & 255);
            byte b3 = 3;
            bArr[3] = b2;
            Terminal.sendArray(bArr, TAG);
            while (System.currentTimeMillis() - System.currentTimeMillis() < 1000) {
            }
            byte b4 = -1;
            this.lastPacket = -1;
            Terminal.sendArray(bArr, TAG);
            long jCurrentTimeMillis = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis < 3000 && this.lastPacket != 200) {
            }
            if (this.lastPacket != 200) {
                Terminal.sendArray(bArr, TAG);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis2 < 100 && Terminal.service.socket.writePending && this.lastPacket != 200) {
            }
            if (this.lastPacket != 200) {
                Terminal.sendArray(bArr, TAG);
            }
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis3 < 1000 && Terminal.service.socket.writePending && this.lastPacket != 200) {
            }
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis4 < 6000 && this.lastPacket != 200 && isAction) {
            }
            this.lastPacket = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
            if (isAction) {
                int i12 = this.typeFirmwareDevice;
                if (i12 < 0) {
                    runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda26
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m575xbd78d4ad();
                        }
                    });
                    z2 = true;
                } else {
                    if (i12 == 0 && z) {
                        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda27
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m576xb10858ee();
                            }
                        });
                    } else {
                        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda28
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m577xa497dd2f();
                            }
                        });
                    }
                    this.needAddress = 0;
                    int i13 = i2 * 2;
                    int i14 = this.endAddr - this.startAddr;
                    int i15 = 0;
                    int i16 = 0;
                    while (true) {
                        b = b3;
                        if (this.needAddress < 0) {
                            break;
                        }
                        int i17 = i7;
                        int i18 = i17;
                        byte b5 = b4;
                        while (true) {
                            int i19 = 15;
                            if (i17 >= 15) {
                                break;
                            }
                            int i20 = i7;
                            while (i7 < i11) {
                                if (((this.bitmap[i17] >> i7) & i6) == 0) {
                                    int i21 = this.needAddress + (((i17 * 8) + i7) * 15);
                                    int i22 = i15 * 20;
                                    bArr[i22] = -43;
                                    i3 = i6;
                                    bArr[i22 + 1] = (byte) (i21 & 255);
                                    bArr[i22 + 2] = (byte) ((i21 >> 8) & i10);
                                    bArr[i22 + 3] = (byte) ((i21 >> 16) & i10);
                                    int i23 = i20;
                                    while (i23 < i19) {
                                        if (i21 + i23 >= i14) {
                                            bArr[i22 + i23 + 4] = b5;
                                        } else {
                                            bArr[i22 + i23 + 4] = this.PicMemory[this.startAddr + i21 + i23];
                                        }
                                        i23++;
                                        i19 = 15;
                                    }
                                    int iCalcCrc8 = i10;
                                    for (int i24 = i20; i24 < 18; i24++) {
                                        iCalcCrc8 = calcCrc8(bArr[i22 + i24 + 1] & i10, iCalcCrc8);
                                    }
                                    bArr[i22 + 19] = (byte) (iCalcCrc8 & 255);
                                    int i25 = i21 + 15;
                                    i15++;
                                    if (i15 >= 2) {
                                        long jCurrentTimeMillis5 = System.currentTimeMillis();
                                        if (jCurrentTimeMillis5 - this.timePacketRead < 500) {
                                            this.timePacketSend = System.currentTimeMillis();
                                            Terminal.sendArray(bArr, TAG);
                                            i5 = i3;
                                        } else if (i16 != 0) {
                                            Log.i(TAG, "Send data, needAddress:" + this.needAddress);
                                            i5 = i20;
                                        } else {
                                            i5 = i16;
                                        }
                                        if (jCurrentTimeMillis5 - this.timePacketSend > 3000) {
                                            this.timePacketSend = System.currentTimeMillis();
                                            Terminal.sendArray(bArr, TAG);
                                        }
                                        long jCurrentTimeMillis6 = System.currentTimeMillis();
                                        while (true) {
                                            long jCurrentTimeMillis7 = System.currentTimeMillis() - jCurrentTimeMillis6;
                                            i4 = i7;
                                            if (jCurrentTimeMillis7 >= i2 && jCurrentTimeMillis7 >= i13) {
                                                break;
                                            } else {
                                                i7 = i4;
                                            }
                                        }
                                        i16 = i5;
                                        i15 = i20;
                                    } else {
                                        i4 = i7;
                                    }
                                    this.updateProgress = (i25 * 100) / i14;
                                    i18 = i3;
                                } else {
                                    i3 = i6;
                                    i4 = i7;
                                }
                                i7 = i4 + 1;
                                i6 = i3;
                                i19 = 15;
                                i10 = 255;
                                i11 = 8;
                            }
                            i17++;
                            i7 = i20;
                            i10 = 255;
                            i11 = 8;
                        }
                        int i26 = i6;
                        int i27 = i7;
                        if (i18 == 0) {
                            Terminal.sendArray(bArr, TAG);
                            while (System.currentTimeMillis() - System.currentTimeMillis() < 50) {
                            }
                        }
                        b3 = b;
                        b4 = b5;
                        i7 = i27;
                        i6 = i26;
                        i10 = 255;
                        i11 = 8;
                    }
                    boolean z3 = i6;
                    byte b6 = i7;
                    Log.i(TAG, "Send data complete, needAddress:" + this.needAddress + ", typeFirmwareDevice:" + this.typeFirmwareDevice);
                    boolean z4 = isAction;
                    if (z4 && !(this.typeFirmwareDevice == 0 && z)) {
                        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda29
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m578x98276170();
                            }
                        });
                        int i28 = this.typeDevice;
                        if (i28 == 2 || i28 == 4) {
                            bArr[b6] = b;
                            bArr[z3 ? 1 : 0] = -86;
                            bArr[2] = b6;
                            bArr[b] = b6;
                            bArr[4] = b6;
                            for (int i29 = b6; i29 < 5; i29++) {
                                Terminal.sendArray(bArr, TAG);
                                while (System.currentTimeMillis() - System.currentTimeMillis() < 50) {
                                }
                            }
                            this.isCrcOk = z3;
                            this.isPacketOk = b6;
                            long jCurrentTimeMillis8 = System.currentTimeMillis();
                            while (System.currentTimeMillis() - jCurrentTimeMillis8 < DragonflyTimersSender.SEND_DELAY_MS && (System.currentTimeMillis() - jCurrentTimeMillis8 <= 2000 || (!this.isPacketOk && isAction))) {
                            }
                            if (this.isPacketOk && isAction) {
                                if (this.isCrcOk) {
                                    runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda30
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.m579x8bb6e5b1();
                                        }
                                    });
                                } else {
                                    runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda31
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.m580x7f4669f2();
                                        }
                                    });
                                }
                            }
                        } else {
                            bArr[b6] = b;
                            bArr[z3 ? 1 : 0] = -86;
                            bArr[2] = b6;
                            bArr[b] = b6;
                            bArr[4] = b6;
                            for (int i30 = b6; i30 < 5; i30++) {
                                Terminal.sendArray(bArr, TAG);
                                while (System.currentTimeMillis() - System.currentTimeMillis() < 50) {
                                }
                            }
                            z2 = z3 ? 1 : 0;
                        }
                    } else if (z4) {
                        bArr[0] = -88;
                        Terminal.sendArray(bArr, TAG);
                        this.isPacketOk = false;
                        long jCurrentTimeMillis9 = System.currentTimeMillis();
                        while (System.currentTimeMillis() - jCurrentTimeMillis9 < DragonflyTimersSender.SEND_DELAY_MS && !this.isPacketOk && isAction) {
                        }
                        this.isPacketOk = true;
                        if (isAction) {
                            if (this.isDownloadFalse) {
                                runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda32
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m581x6d9bc788();
                                    }
                                });
                            } else {
                                runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda20
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m582x612b4bc9();
                                    }
                                });
                                bArr[0] = -90;
                                bArr[1] = -90;
                                Terminal.sendArray(bArr, TAG);
                                this.isPacketOk = false;
                                long jCurrentTimeMillis10 = System.currentTimeMillis();
                                while (System.currentTimeMillis() - jCurrentTimeMillis10 < 5000 && (System.currentTimeMillis() - jCurrentTimeMillis10 <= 2000 || (!this.isPacketOk && isAction))) {
                                }
                                bArr[0] = -88;
                                Terminal.sendArray(bArr, TAG);
                                this.isPacketOk = false;
                                this.updateProgress = 100;
                                long jCurrentTimeMillis11 = System.currentTimeMillis();
                                while (System.currentTimeMillis() - jCurrentTimeMillis11 < DragonflyTimersSender.SEND_DELAY_MS && (System.currentTimeMillis() - jCurrentTimeMillis11 <= 2000 || (!this.isPacketOk && isAction))) {
                                }
                                this.isPacketOk = true;
                                this.isCrcOk = true;
                                if (isAction) {
                                    runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda21
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.m583x54bad00a();
                                        }
                                    });
                                }
                                bArr[0] = b;
                                bArr[1] = -86;
                                bArr[2] = 0;
                                bArr[b] = 0;
                                bArr[4] = 0;
                                Terminal.sendArray(bArr, TAG);
                                while (System.currentTimeMillis() - System.currentTimeMillis() < 100) {
                                }
                                Terminal.sendArray(bArr, TAG);
                                while (System.currentTimeMillis() - System.currentTimeMillis() < 100) {
                                }
                                Terminal.sendArray(bArr, TAG);
                                while (System.currentTimeMillis() - System.currentTimeMillis() < 100) {
                                }
                            }
                        }
                    }
                    z2 = true;
                }
            } else {
                z2 = true;
            }
        } else {
            z2 = true;
        }
        enableMainButtons(z2);
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareNationsCompression$51$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m572xe2ca47ea() {
        this.text_updateInfo2.setText(getString(R.string.update_open_bin));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareNationsCompression$52$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m573xd659cc2b() {
        this.text_updateInfo2.setText(getString(R.string.update_not_open_bin));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareNationsCompression$53$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m574xc9e9506c() {
        this.text_updateInfo2.setText(getString(R.string.update_clear_memory));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareNationsCompression$54$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m575xbd78d4ad() {
        this.text_updateInfo2.setText(getString(R.string.update_no_access));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareNationsCompression$55$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m576xb10858ee() {
        this.text_updateInfo2.setText(getString(R.string.update_download_firmware) + this.version[0] + "." + this.version[1] + "." + this.version[2] + "." + this.version[3]);
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareNationsCompression$56$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m577xa497dd2f() {
        this.text_updateInfo2.setText(getString(R.string.update_storage_firmware) + this.version[0] + "." + this.version[1] + "." + this.version[2] + "." + this.version[3]);
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareNationsCompression$57$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m578x98276170() {
        this.text_updateInfo2.setText(getString(R.string.update_is_stored));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareNationsCompression$58$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m579x8bb6e5b1() {
        this.text_updateInfo2.setText(getString(R.string.update_upgraded));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareNationsCompression$59$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m580x7f4669f2() {
        this.text_updateInfo2.setText(getString(R.string.update_bad_crc));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareNationsCompression$60$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m581x6d9bc788() {
        this.text_updateInfo2.setText(getString(R.string.update_error_download));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareNationsCompression$61$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m582x612b4bc9() {
        this.text_updateInfo2.setText(getString(R.string.update_write_to_memory));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareNationsCompression$62$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m583x54bad00a() {
        this.text_updateInfo2.setText(getString(R.string.update_upgraded));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareNationsCompression$63$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m584x484a544b() {
        this.text_updateInfo2.setText(getString(R.string.update_bad_crc));
    }

    public void downloadFirmwareOnServer(final String str) {
        new Thread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda53
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m585xee789344(str);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareOnServer$64$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m585xee789344(String str) {
        int i;
        this.serverName = str;
        int i2 = 0;
        String str2 = "";
        int i3 = 0;
        while (i2 < 100000) {
            this.serverResult = -1;
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra(Intents.INTENT_UPDATE_GET_FIRMWARE, true);
            intent.putExtra("firmware_name", str);
            intent.putExtra("firmware_line", i2);
            intent.putExtra("firmware_quantity", 300);
            sendBroadcast(intent);
            do {
                i = this.serverResult;
            } while (i == -1);
            if (i == 1) {
                str2 = str2 + this.serverData;
                i2 += 300;
            } else if (i == 0 || (i3 = i3 + 1) >= 10) {
                return;
            }
        }
    }

    public void viewUpdateInfo(int[] iArr) {
        String str = this.versionBootloader;
        int i = iArr[8];
        this.isDownloadFalse = i == 1;
        this.isCrcOk = iArr[7] == 1;
        this.shortCrc = (byte) i;
        int i2 = iArr[9];
        this.needAddress = i2;
        int i3 = i2 + (iArr[10] << 8);
        this.needAddress = i3;
        int i4 = i3 + (iArr[11] << 16);
        this.needAddress = i4;
        if (i4 == 16777215) {
            this.needAddress = -1;
        }
        this.isClearMemoryMain = iArr[12] & 255;
        int i5 = iArr[13];
        this.versionBootloaderA = (i5 >> 4) & 15;
        this.versionBootloaderB = i5 & 15;
        this.versionBootloader = this.versionBootloaderA + "." + this.versionBootloaderB;
        this.lastPacket = iArr[14] & 255;
        if (str == null) {
            listFile();
            viewListPanel();
        }
    }

    public void setUpdate(int[] iArr) {
        getPreferences(0).edit().apply();
    }

    public void onClickUpdate(View view) {
        if (isAction) {
            if (this.filePostionSelected != 0) {
                for (int i = 0; i < 262144; i++) {
                    this.PicMemory[i] = -1;
                }
                this.pointOnServer = 0;
                this.updateProgress = 0;
                this.endAddr = ViewCompat.MEASURED_SIZE_MASK;
                this.startAddr = this.listFirmwares.get(this.positionListFirmwares).startAddrFirmware;
                if (this.listFirmwares.get(this.positionListFirmwares).fileName == -10) {
                    downloadModem(this.listFirmwares.get(this.positionListFirmwares).version);
                    return;
                }
                if (Terminal.service == null || Terminal.service.socket == null) {
                    return;
                }
                if (this.listFirmwares.get(this.positionListFirmwares).fileName > 0) {
                    downloadFirmware(this.listFirmwares.get(this.positionListFirmwares).fileName, true, 2);
                    return;
                }
                if (this.listFirmwares.get(this.positionListFirmwares).fileName == 0) {
                    this.IMAGES = this.IMAGES_2;
                    downloadImages(1, true);
                    return;
                }
                if (this.listFirmwares.get(this.positionListFirmwares).fileName == -1) {
                    this.IMAGES = this.IMAGES_2;
                    downloadImages(1, false);
                    return;
                }
                if (this.listFirmwares.get(this.positionListFirmwares).fileName == -3) {
                    this.IMAGES = this.IMAGES_3;
                    downloadImages(1, false);
                    return;
                }
                if (this.listFirmwares.get(this.positionListFirmwares).fileName == -4) {
                    this.IMAGES = this.IMAGES_4;
                    downloadImages(1, false);
                    return;
                } else if (this.listFirmwares.get(this.positionListFirmwares).fileName == -9) {
                    this.IMAGES = this.IMAGES_MAZ;
                    downloadImages(1, false);
                    return;
                } else {
                    if (this.listFirmwares.get(this.positionListFirmwares).fileName == -5) {
                        this.IMAGES = this.IMAGES_50;
                        downloadImages(1, false);
                        return;
                    }
                    return;
                }
            }
            Toast.makeText(getApplicationContext(), getString(R.string.update_select_version), 0).show();
        }
    }

    public void onClickTest(View view) {
        downloadFirmwareOnServer("12.0.2.2");
    }

    public void viewListPanel() {
        ListView listView = (ListView) findViewById(R.id.list_panel);
        if (listView != null) {
            this.arrayListPanel.clear();
            for (String str : this.listFirmwarePanel) {
                HashMap<String, Object> map = new HashMap<>();
                map.put(TIME, str);
                this.arrayListPanel.add(map);
            }
            AnonymousClass1 anonymousClass1 = null;
            if (this.adapterListPanel != null) {
                this.adapterListPanel = null;
            }
            this.adapterListPanel = new SimpleAdapter(this, this.arrayListPanel, R.layout.list_update, new String[]{TIME, TITLE, DESCRIPTION, ICON}, new int[]{R.id.text_time, R.id.text1, R.id.text2, R.id.img});
            Parcelable parcelableOnSaveInstanceState = listView.onSaveInstanceState();
            listView.setAdapter((ListAdapter) this.adapterListPanel);
            listView.onRestoreInstanceState(parcelableOnSaveInstanceState);
            listView.setOnItemClickListener(new DrawerItemClickListener(this, anonymousClass1));
            listView.smoothScrollToPosition(listView.getCount() - 1);
            listView.setTag("panel");
        }
    }

    private class DrawerItemClickListener implements AdapterView.OnItemClickListener {
        private DrawerItemClickListener() {
        }

        /* synthetic */ DrawerItemClickListener(CheckUpdateActivity checkUpdateActivity, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            if (!(adapterView.getTag() != null ? adapterView.getTag().toString() : "").equals("panel") || CheckUpdateActivity.this.listFirmwarePanel.size() <= i) {
                return;
            }
            CheckUpdateActivity.this.filePostionSelected = i + 1;
            CheckUpdateActivity.this.positionListFirmwares = i;
            TextView textView = (TextView) CheckUpdateActivity.this.findViewById(R.id.text_updateInfo4);
            if (textView != null) {
                textView.setText(CheckUpdateActivity.this.listFirmwares.get(i).description);
            }
            view.setSelected(true);
        }
    }

    private void listFile() {
        boolean z;
        try {
            String str = this.versionPanel;
            if (str == null || str.length() < 7) {
                z = false;
            } else {
                String[] strArrSplit = this.versionPanel.split("\\.");
                int[] iArr = new int[strArrSplit.length];
                if (!strArrSplit[0].equals("-")) {
                    for (int i = 0; i < strArrSplit.length; i++) {
                        iArr[i] = Integer.parseInt(strArrSplit[i]);
                    }
                }
                this.listFirmwares.clear();
                int i2 = iArr[0];
                if (i2 != 8) {
                    if (i2 == 12) {
                        ListFirmwares listFirmwares = new ListFirmwares();
                        listFirmwares.name = "BLE Adapter, version 12.0.2.9";
                        listFirmwares.description = "";
                        listFirmwares.fileName = R.raw.adapter_12_0_2_9;
                        listFirmwares.startAddrFirmware = 0;
                        listFirmwares.startAddrCrc = 1024;
                        listFirmwares.endAddrCrc = 1035;
                        listFirmwares.counter = 1;
                        listFirmwares.isAddInfo = false;
                        this.listFirmwares.add(listFirmwares);
                        ListFirmwares listFirmwares2 = new ListFirmwares();
                        listFirmwares2.name = "Modem Autoterm (ECO), version 2.0.2.15";
                        listFirmwares2.version = "2.0.2.15";
                        listFirmwares2.description = "";
                        listFirmwares2.fileName = -10;
                        listFirmwares2.startAddrFirmware = 49152;
                        listFirmwares2.startAddrCrc = 114688;
                        listFirmwares2.endAddrCrc = 114694;
                        listFirmwares2.counter = 1;
                        listFirmwares2.isAddInfo = false;
                        this.listFirmwares.add(listFirmwares2);
                    } else if (i2 == 42) {
                        ListFirmwares listFirmwares3 = new ListFirmwares();
                        listFirmwares3.name = "Modem DragonFly, version 42.0.2.18";
                        listFirmwares3.description = "";
                        listFirmwares3.fileName = R.raw.modem_42_0_2_18;
                        listFirmwares3.startAddrFirmware = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        listFirmwares3.startAddrCrc = 245760;
                        listFirmwares3.endAddrCrc = 245766;
                        listFirmwares3.counter = 1;
                        listFirmwares3.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares3);
                    } else if (i2 != 126) {
                        z = false;
                    } else {
                        int i3 = iArr[2];
                        if (i3 == 30) {
                            ListFirmwares listFirmwares4 = new ListFirmwares();
                            listFirmwares4.name = "Bootloader PU-28 (CAN3), version 15.3";
                            listFirmwares4.description = "";
                            listFirmwares4.fileName = R.raw.pu28_boot_15_3;
                            listFirmwares4.startAddrFirmware = 49152;
                            listFirmwares4.startAddrCrc = 114688;
                            listFirmwares4.endAddrCrc = 1048575;
                            listFirmwares4.counter = 1;
                            listFirmwares4.isAddInfo = true;
                            this.listFirmwares.add(listFirmwares4);
                            ListFirmwares listFirmwares5 = new ListFirmwares();
                            listFirmwares5.name = "PU-28 (CAN3), version 126.0.30.50 Canada";
                            listFirmwares5.description = "";
                            listFirmwares5.fileName = R.raw.pu28_126_0_30_50_canada;
                            listFirmwares5.startAddrFirmware = 49152;
                            listFirmwares5.startAddrCrc = 114688;
                            listFirmwares5.endAddrCrc = 1048575;
                            listFirmwares5.counter = 1;
                            listFirmwares5.isAddInfo = true;
                            this.listFirmwares.add(listFirmwares5);
                            if (iArr[3] < 50) {
                                ListFirmwares listFirmwares6 = new ListFirmwares();
                                listFirmwares6.name = "Images PU-28 CAN3";
                                listFirmwares6.description = "";
                                listFirmwares6.fileName = -3;
                                listFirmwares6.startAddrFirmware = 49152;
                                listFirmwares6.startAddrCrc = 114688;
                                listFirmwares6.endAddrCrc = 1048575;
                                listFirmwares6.counter = 1;
                                listFirmwares6.isAddInfo = true;
                                this.listFirmwares.add(listFirmwares6);
                            } else {
                                ListFirmwares listFirmwares7 = new ListFirmwares();
                                listFirmwares7.name = "Images PU-28 CAN3 version > 49";
                                listFirmwares7.description = "";
                                listFirmwares7.fileName = -5;
                                listFirmwares7.startAddrFirmware = 49152;
                                listFirmwares7.startAddrCrc = 114688;
                                listFirmwares7.endAddrCrc = 1048575;
                                listFirmwares7.counter = 1;
                                listFirmwares7.isAddInfo = true;
                                this.listFirmwares.add(listFirmwares7);
                            }
                            ListFirmwares listFirmwares8 = new ListFirmwares();
                            listFirmwares8.name = "Firmware Binar-10 (34.0.3.9 12v)";
                            listFirmwares8.description = "";
                            listFirmwares8.fileName = R.raw.heater_34_0_3_9_12v;
                            listFirmwares8.startAddrFirmware = 32768;
                            listFirmwares8.startAddrCrc = 114688;
                            listFirmwares8.endAddrCrc = 1048575;
                            listFirmwares8.counter = 1;
                            listFirmwares8.isAddInfo = true;
                            this.listFirmwares.add(listFirmwares8);
                            ListFirmwares listFirmwares9 = new ListFirmwares();
                            listFirmwares9.name = "Firmware Binar-10 (34.0.3.9 24v)";
                            listFirmwares9.description = "";
                            listFirmwares9.fileName = R.raw.heater_34_0_3_9_24v;
                            listFirmwares9.startAddrFirmware = 32768;
                            listFirmwares9.startAddrCrc = 114688;
                            listFirmwares9.endAddrCrc = 1048575;
                            listFirmwares9.counter = 1;
                            listFirmwares9.isAddInfo = true;
                            this.listFirmwares.add(listFirmwares9);
                        } else if (i3 == 39) {
                            ListFirmwares listFirmwares10 = new ListFirmwares();
                            listFirmwares10.name = "Bootloader PU-28 (CAN3), version 15.3";
                            listFirmwares10.description = "";
                            listFirmwares10.fileName = R.raw.pu28_boot_15_3;
                            listFirmwares10.startAddrFirmware = 49152;
                            listFirmwares10.startAddrCrc = 114688;
                            listFirmwares10.endAddrCrc = 1048575;
                            listFirmwares10.counter = 1;
                            listFirmwares10.isAddInfo = true;
                            this.listFirmwares.add(listFirmwares10);
                            ListFirmwares listFirmwares11 = new ListFirmwares();
                            listFirmwares11.name = "PU-28 (CAN3 MAZ), version 126.0.30.41";
                            listFirmwares11.description = "";
                            listFirmwares11.fileName = R.raw.pu28_126_0_30_41;
                            listFirmwares11.startAddrFirmware = 49152;
                            listFirmwares11.startAddrCrc = 114688;
                            listFirmwares11.endAddrCrc = 1048575;
                            listFirmwares11.counter = 1;
                            listFirmwares11.isAddInfo = true;
                            this.listFirmwares.add(listFirmwares11);
                            ListFirmwares listFirmwares12 = new ListFirmwares();
                            listFirmwares12.name = "Images PU-28 CAN3 MAZ";
                            listFirmwares12.description = "";
                            listFirmwares12.fileName = -9;
                            listFirmwares12.startAddrFirmware = 49152;
                            listFirmwares12.startAddrCrc = 114688;
                            listFirmwares12.endAddrCrc = 1048575;
                            listFirmwares12.counter = 1;
                            listFirmwares12.isAddInfo = true;
                            this.listFirmwares.add(listFirmwares12);
                            ListFirmwares listFirmwares13 = new ListFirmwares();
                            listFirmwares13.name = "Firmware Binar-10 (34.0.3.9 12v)";
                            listFirmwares13.description = "";
                            listFirmwares13.fileName = R.raw.heater_34_0_3_9_12v;
                            listFirmwares13.startAddrFirmware = 32768;
                            listFirmwares13.startAddrCrc = 114688;
                            listFirmwares13.endAddrCrc = 1048575;
                            listFirmwares13.counter = 1;
                            listFirmwares13.isAddInfo = true;
                            this.listFirmwares.add(listFirmwares13);
                            ListFirmwares listFirmwares14 = new ListFirmwares();
                            listFirmwares14.name = "Firmware Binar-10 (34.0.3.9 24v)";
                            listFirmwares14.description = "";
                            listFirmwares14.fileName = R.raw.heater_34_0_3_9_24v;
                            listFirmwares14.startAddrFirmware = 32768;
                            listFirmwares14.startAddrCrc = 114688;
                            listFirmwares14.endAddrCrc = 1048575;
                            listFirmwares14.counter = 1;
                            listFirmwares14.isAddInfo = true;
                            this.listFirmwares.add(listFirmwares14);
                        } else if (i3 == 2) {
                            ListFirmwares listFirmwares15 = new ListFirmwares();
                            listFirmwares15.name = "PU-28 (CAN), version 126.0.2.39";
                            listFirmwares15.description = "";
                            listFirmwares15.fileName = R.raw.pu28_126_0_2_39;
                            listFirmwares15.startAddrFirmware = 32768;
                            listFirmwares15.startAddrCrc = 114688;
                            listFirmwares15.endAddrCrc = 1048575;
                            listFirmwares15.counter = 1;
                            listFirmwares15.isAddInfo = false;
                            this.listFirmwares.add(listFirmwares15);
                            ListFirmwares listFirmwares16 = new ListFirmwares();
                            listFirmwares16.name = "Images PU-28 (GEN1)";
                            listFirmwares16.description = "";
                            listFirmwares16.fileName = -1;
                            listFirmwares16.startAddrFirmware = 32768;
                            listFirmwares16.startAddrCrc = 114688;
                            listFirmwares16.endAddrCrc = 1048575;
                            listFirmwares16.counter = 1;
                            listFirmwares16.isAddInfo = false;
                            this.listFirmwares.add(listFirmwares16);
                            ListFirmwares listFirmwares17 = new ListFirmwares();
                            listFirmwares17.name = "Firmware Binar-10 (34.0.3.9 12v)";
                            listFirmwares17.description = "";
                            listFirmwares17.fileName = R.raw.heater_34_0_3_9_12v;
                            listFirmwares17.startAddrFirmware = 32768;
                            listFirmwares17.startAddrCrc = 114688;
                            listFirmwares17.endAddrCrc = 1048575;
                            listFirmwares17.counter = 1;
                            listFirmwares17.isAddInfo = false;
                            this.listFirmwares.add(listFirmwares17);
                            ListFirmwares listFirmwares18 = new ListFirmwares();
                            listFirmwares18.name = "Firmware Binar-10 (34.0.3.9 24v)";
                            listFirmwares18.description = "";
                            listFirmwares18.fileName = R.raw.heater_34_0_3_9_24v;
                            listFirmwares18.startAddrFirmware = 32768;
                            listFirmwares18.startAddrCrc = 114688;
                            listFirmwares18.endAddrCrc = 1048575;
                            listFirmwares18.counter = 1;
                            listFirmwares18.isAddInfo = false;
                            this.listFirmwares.add(listFirmwares18);
                        } else {
                            ListFirmwares listFirmwares19 = new ListFirmwares();
                            listFirmwares19.name = "Bootloader PU-28 (CAN2), version 13.3";
                            listFirmwares19.description = "";
                            listFirmwares19.fileName = R.raw.pu28_boot_13_3;
                            listFirmwares19.startAddrFirmware = 49152;
                            listFirmwares19.startAddrCrc = 114688;
                            listFirmwares19.endAddrCrc = 1048575;
                            listFirmwares19.counter = 1;
                            listFirmwares19.isAddInfo = false;
                            this.listFirmwares.add(listFirmwares19);
                            ListFirmwares listFirmwares20 = new ListFirmwares();
                            listFirmwares20.name = "PU-28 (CAN2), version 126.0.102.41";
                            listFirmwares20.description = "";
                            listFirmwares20.fileName = R.raw.pu28_126_0_102_41;
                            listFirmwares20.startAddrFirmware = 49152;
                            listFirmwares20.startAddrCrc = 114688;
                            listFirmwares20.endAddrCrc = 1048575;
                            listFirmwares20.counter = 1;
                            listFirmwares20.isAddInfo = false;
                            this.listFirmwares.add(listFirmwares20);
                            ListFirmwares listFirmwares21 = new ListFirmwares();
                            listFirmwares21.name = "Images PU-28 CAN2";
                            listFirmwares21.description = "";
                            listFirmwares21.fileName = -1;
                            listFirmwares21.startAddrFirmware = 49152;
                            listFirmwares21.startAddrCrc = 114688;
                            listFirmwares21.endAddrCrc = 1048575;
                            listFirmwares21.counter = 1;
                            listFirmwares21.isAddInfo = false;
                            this.listFirmwares.add(listFirmwares21);
                            ListFirmwares listFirmwares22 = new ListFirmwares();
                            listFirmwares22.name = "Firmware Binar-10 (34.0.3.9 12v)";
                            listFirmwares22.description = "";
                            listFirmwares22.fileName = R.raw.heater_34_0_3_9_12v;
                            listFirmwares22.startAddrFirmware = 32768;
                            listFirmwares22.startAddrCrc = 114688;
                            listFirmwares22.endAddrCrc = 1048575;
                            listFirmwares22.counter = 1;
                            listFirmwares22.isAddInfo = false;
                            this.listFirmwares.add(listFirmwares22);
                            ListFirmwares listFirmwares23 = new ListFirmwares();
                            listFirmwares23.name = "Firmware Binar-10 (34.0.3.9 24v)";
                            listFirmwares23.description = "";
                            listFirmwares23.fileName = R.raw.heater_34_0_3_9_24v;
                            listFirmwares23.startAddrFirmware = 32768;
                            listFirmwares23.startAddrCrc = 114688;
                            listFirmwares23.endAddrCrc = 1048575;
                            listFirmwares23.counter = 1;
                            listFirmwares23.isAddInfo = false;
                            this.listFirmwares.add(listFirmwares23);
                        }
                    }
                    z = true;
                } else {
                    int i4 = iArr[2];
                    if (i4 == 31 || i4 == 33) {
                        ListFirmwares listFirmwares24 = new ListFirmwares();
                        listFirmwares24.name = "Bootloader PU-28 (GEN3), version 14.3";
                        listFirmwares24.description = "";
                        listFirmwares24.fileName = R.raw.pu28_boot_14_3;
                        listFirmwares24.startAddrFirmware = 49152;
                        listFirmwares24.startAddrCrc = 114688;
                        listFirmwares24.endAddrCrc = 1048575;
                        listFirmwares24.counter = 1;
                        listFirmwares24.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares24);
                        ListFirmwares listFirmwares25 = new ListFirmwares();
                        listFirmwares25.name = "PU-28 (GEN3), version 8.0.31.50";
                        listFirmwares25.description = getString(R.string.update_description_31v41);
                        listFirmwares25.fileName = R.raw.pu28_8_0_31_50;
                        listFirmwares25.startAddrFirmware = 49152;
                        listFirmwares25.startAddrCrc = 114688;
                        listFirmwares25.endAddrCrc = 1048575;
                        listFirmwares25.counter = 1;
                        listFirmwares25.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares25);
                        if (iArr[3] < 50) {
                            ListFirmwares listFirmwares26 = new ListFirmwares();
                            listFirmwares26.name = "Images PU-28 GEN3 version < 50";
                            listFirmwares26.description = "";
                            listFirmwares26.fileName = -3;
                            listFirmwares26.startAddrFirmware = 49152;
                            listFirmwares26.startAddrCrc = 114688;
                            listFirmwares26.endAddrCrc = 1048575;
                            listFirmwares26.counter = 1;
                            listFirmwares26.isAddInfo = true;
                            this.listFirmwares.add(listFirmwares26);
                        } else {
                            ListFirmwares listFirmwares27 = new ListFirmwares();
                            listFirmwares27.name = "Images PU-28 GEN3 version > 49";
                            listFirmwares27.description = "";
                            listFirmwares27.fileName = -5;
                            listFirmwares27.startAddrFirmware = 49152;
                            listFirmwares27.startAddrCrc = 114688;
                            listFirmwares27.endAddrCrc = 1048575;
                            listFirmwares27.counter = 1;
                            listFirmwares27.isAddInfo = true;
                            this.listFirmwares.add(listFirmwares27);
                        }
                    } else if (i4 == 1) {
                        ListFirmwares listFirmwares28 = new ListFirmwares();
                        listFirmwares28.name = "PU-28 (TM), version 8.0.1.39";
                        listFirmwares28.description = "";
                        listFirmwares28.fileName = R.raw.pu28_8_0_3_39;
                        listFirmwares28.startAddrFirmware = 32768;
                        listFirmwares28.startAddrCrc = 114688;
                        listFirmwares28.endAddrCrc = 1048575;
                        listFirmwares28.counter = 1;
                        listFirmwares28.isAddInfo = false;
                        this.listFirmwares.add(listFirmwares28);
                        ListFirmwares listFirmwares29 = new ListFirmwares();
                        listFirmwares29.name = "Images PU-28 (TM)";
                        listFirmwares29.description = "";
                        listFirmwares29.fileName = -1;
                        listFirmwares29.startAddrFirmware = 32768;
                        listFirmwares29.startAddrCrc = 114688;
                        listFirmwares29.endAddrCrc = 1048575;
                        listFirmwares29.counter = 1;
                        listFirmwares29.isAddInfo = false;
                        this.listFirmwares.add(listFirmwares29);
                    } else if (i4 == 3) {
                        ListFirmwares listFirmwares30 = new ListFirmwares();
                        listFirmwares30.name = "PU-28 (GEN1), version 8.0.3.39";
                        listFirmwares30.description = "";
                        listFirmwares30.fileName = R.raw.pu28_8_0_3_39;
                        listFirmwares30.startAddrFirmware = 32768;
                        listFirmwares30.startAddrCrc = 114688;
                        listFirmwares30.endAddrCrc = 1048575;
                        listFirmwares30.counter = 1;
                        listFirmwares30.isAddInfo = false;
                        this.listFirmwares.add(listFirmwares30);
                        ListFirmwares listFirmwares31 = new ListFirmwares();
                        listFirmwares31.name = "Images PU-28 (GEN1)";
                        listFirmwares31.description = "";
                        listFirmwares31.fileName = -1;
                        listFirmwares31.startAddrFirmware = 32768;
                        listFirmwares31.startAddrCrc = 114688;
                        listFirmwares31.endAddrCrc = 1048575;
                        listFirmwares31.counter = 1;
                        listFirmwares31.isAddInfo = false;
                        this.listFirmwares.add(listFirmwares31);
                    } else {
                        z = false;
                    }
                    z = true;
                }
                ListFirmwares listFirmwares32 = new ListFirmwares();
                listFirmwares32.name = "Images PU-28 GEN3 from file";
                listFirmwares32.description = "";
                listFirmwares32.fileName = 0;
                listFirmwares32.startAddrFirmware = 49152;
                listFirmwares32.startAddrCrc = 114688;
                listFirmwares32.endAddrCrc = 1048575;
                listFirmwares32.counter = 1;
                listFirmwares32.isAddInfo = true;
                this.listFirmwares.add(listFirmwares32);
                ListFirmwares listFirmwares33 = new ListFirmwares();
                listFirmwares33.name = "Images PU-28 CAN3 MAZ";
                listFirmwares33.description = "";
                listFirmwares33.fileName = -9;
                listFirmwares33.startAddrFirmware = 49152;
                listFirmwares33.startAddrCrc = 114688;
                listFirmwares33.endAddrCrc = 1048575;
                listFirmwares33.counter = 1;
                listFirmwares33.isAddInfo = true;
                this.listFirmwares.add(listFirmwares33);
                this.listFirmwarePanel.clear();
                for (int i5 = 0; i5 < this.listFirmwares.size(); i5++) {
                    this.listFirmwarePanel.add(this.listFirmwares.get(i5).name);
                }
            }
            if (z) {
                return;
            }
            this.listFirmwares.clear();
            String str2 = this.versionBootloader;
            if (str2 != null) {
                if (str2.equals("1.0") || this.versionBootloader.equals("1.1")) {
                    ListFirmwares listFirmwares34 = new ListFirmwares();
                    listFirmwares34.name = "BLE Adapter, version 12.0.2.9";
                    listFirmwares34.description = "";
                    listFirmwares34.fileName = R.raw.adapter_12_0_2_9;
                    listFirmwares34.startAddrFirmware = 0;
                    listFirmwares34.startAddrCrc = 1024;
                    listFirmwares34.endAddrCrc = 1035;
                    listFirmwares34.counter = 1;
                    listFirmwares34.isAddInfo = false;
                    this.listFirmwares.add(listFirmwares34);
                    ListFirmwares listFirmwares35 = new ListFirmwares();
                    listFirmwares35.name = "Modem Autoterm (ECO), version 2.0.2.15";
                    listFirmwares35.version = "2.0.2.15";
                    listFirmwares35.description = "";
                    listFirmwares35.fileName = -10;
                    listFirmwares35.startAddrFirmware = 49152;
                    listFirmwares35.startAddrCrc = 114688;
                    listFirmwares35.endAddrCrc = 114694;
                    listFirmwares35.counter = 1;
                    listFirmwares35.isAddInfo = false;
                    this.listFirmwares.add(listFirmwares35);
                } else {
                    int i6 = this.versionBootloaderA;
                    if (i6 == 4) {
                        ListFirmwares listFirmwares36 = new ListFirmwares();
                        listFirmwares36.name = "Modem DragonFly, version 42.0.2.18";
                        listFirmwares36.description = "";
                        listFirmwares36.fileName = R.raw.modem_42_0_2_18;
                        listFirmwares36.startAddrFirmware = ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                        listFirmwares36.startAddrCrc = 245760;
                        listFirmwares36.endAddrCrc = 245766;
                        listFirmwares36.counter = 1;
                        listFirmwares36.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares36);
                    } else if (i6 == 13) {
                        ListFirmwares listFirmwares37 = new ListFirmwares();
                        listFirmwares37.name = "Bootloader PU-28 (CAN2), version 13.3";
                        listFirmwares37.description = "";
                        listFirmwares37.fileName = R.raw.pu28_boot_13_3;
                        listFirmwares37.startAddrFirmware = 49152;
                        listFirmwares37.startAddrCrc = 114688;
                        listFirmwares37.endAddrCrc = 1048575;
                        listFirmwares37.counter = 1;
                        listFirmwares37.isAddInfo = false;
                        this.listFirmwares.add(listFirmwares37);
                        ListFirmwares listFirmwares38 = new ListFirmwares();
                        listFirmwares38.name = "PU-28 (CAN2), version 126.0.102.41";
                        listFirmwares38.description = "";
                        listFirmwares38.fileName = R.raw.pu28_126_0_102_41;
                        listFirmwares38.startAddrFirmware = 49152;
                        listFirmwares38.startAddrCrc = 114688;
                        listFirmwares38.endAddrCrc = 1048575;
                        listFirmwares38.counter = 1;
                        listFirmwares38.isAddInfo = false;
                        this.listFirmwares.add(listFirmwares38);
                        ListFirmwares listFirmwares39 = new ListFirmwares();
                        listFirmwares39.name = "Images PU-28 CAN2";
                        listFirmwares39.description = "";
                        listFirmwares39.fileName = -1;
                        listFirmwares39.startAddrFirmware = 49152;
                        listFirmwares39.startAddrCrc = 114688;
                        listFirmwares39.endAddrCrc = 1048575;
                        listFirmwares39.counter = 1;
                        listFirmwares39.isAddInfo = false;
                        this.listFirmwares.add(listFirmwares39);
                    } else if (i6 == 14) {
                        ListFirmwares listFirmwares40 = new ListFirmwares();
                        listFirmwares40.name = "Bootloader PU-28 (GEN3), version 14.3";
                        listFirmwares40.description = "";
                        listFirmwares40.fileName = R.raw.pu28_boot_14_3;
                        listFirmwares40.startAddrFirmware = 49152;
                        listFirmwares40.startAddrCrc = 114688;
                        listFirmwares40.endAddrCrc = 1048575;
                        listFirmwares40.counter = 1;
                        listFirmwares40.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares40);
                        ListFirmwares listFirmwares41 = new ListFirmwares();
                        listFirmwares41.name = "PU-28 (GEN3), version 8.0.31.50";
                        listFirmwares41.description = getString(R.string.update_description_31v41);
                        listFirmwares41.fileName = R.raw.pu28_8_0_31_50;
                        listFirmwares41.startAddrFirmware = 49152;
                        listFirmwares41.startAddrCrc = 114688;
                        listFirmwares41.endAddrCrc = 1048575;
                        listFirmwares41.counter = 1;
                        listFirmwares41.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares41);
                        ListFirmwares listFirmwares42 = new ListFirmwares();
                        listFirmwares42.name = "Images PU-28 GEN3 version > 49";
                        listFirmwares42.description = "";
                        listFirmwares42.fileName = -5;
                        listFirmwares42.startAddrFirmware = 49152;
                        listFirmwares42.startAddrCrc = 114688;
                        listFirmwares42.endAddrCrc = 1048575;
                        listFirmwares42.counter = 1;
                        listFirmwares42.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares42);
                    } else if (i6 == 15) {
                        ListFirmwares listFirmwares43 = new ListFirmwares();
                        listFirmwares43.name = "Bootloader PU-28 (CAN3), version 15.3";
                        listFirmwares43.description = "";
                        listFirmwares43.fileName = R.raw.pu28_boot_15_3;
                        listFirmwares43.startAddrFirmware = 49152;
                        listFirmwares43.startAddrCrc = 114688;
                        listFirmwares43.endAddrCrc = 1048575;
                        listFirmwares43.counter = 1;
                        listFirmwares43.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares43);
                        ListFirmwares listFirmwares44 = new ListFirmwares();
                        listFirmwares44.name = "PU-28 (CAN3), version 126.0.30.50 Canada";
                        listFirmwares44.description = "";
                        listFirmwares44.fileName = R.raw.pu28_126_0_30_50_canada;
                        listFirmwares44.startAddrFirmware = 49152;
                        listFirmwares44.startAddrCrc = 114688;
                        listFirmwares44.endAddrCrc = 1048575;
                        listFirmwares44.counter = 1;
                        listFirmwares44.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares44);
                        ListFirmwares listFirmwares45 = new ListFirmwares();
                        listFirmwares45.name = "Images PU-28 CAN3";
                        listFirmwares45.description = "";
                        listFirmwares45.fileName = -3;
                        listFirmwares45.startAddrFirmware = 49152;
                        listFirmwares45.startAddrCrc = 114688;
                        listFirmwares45.endAddrCrc = 1048575;
                        listFirmwares45.counter = 1;
                        listFirmwares45.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares45);
                        ListFirmwares listFirmwares46 = new ListFirmwares();
                        listFirmwares46.name = "Images PU-28 CAN3 version > 49";
                        listFirmwares46.description = "";
                        listFirmwares46.fileName = -5;
                        listFirmwares46.startAddrFirmware = 49152;
                        listFirmwares46.startAddrCrc = 114688;
                        listFirmwares46.endAddrCrc = 1048575;
                        listFirmwares46.counter = 1;
                        listFirmwares46.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares46);
                    }
                }
                z = true;
            }
            if (!z) {
                ListFirmwares listFirmwares47 = new ListFirmwares();
                listFirmwares47.name = "BLE Adapter, version 12.0.2.9";
                listFirmwares47.description = "";
                listFirmwares47.fileName = R.raw.adapter_12_0_2_9;
                listFirmwares47.startAddrFirmware = 0;
                listFirmwares47.startAddrCrc = 1024;
                listFirmwares47.endAddrCrc = 1035;
                listFirmwares47.counter = 1;
                listFirmwares47.isAddInfo = false;
                this.listFirmwares.add(listFirmwares47);
                ListFirmwares listFirmwares48 = new ListFirmwares();
                listFirmwares48.name = "PU-28, version 8.0.3.39";
                listFirmwares48.description = "";
                listFirmwares48.fileName = R.raw.pu28_8_0_3_39;
                listFirmwares48.startAddrFirmware = 32768;
                listFirmwares48.startAddrCrc = 114688;
                listFirmwares48.endAddrCrc = 1048575;
                listFirmwares48.counter = 1;
                listFirmwares48.isAddInfo = false;
                this.listFirmwares.add(listFirmwares48);
                ListFirmwares listFirmwares49 = new ListFirmwares();
                listFirmwares49.name = "Images PU-28 GEN1";
                listFirmwares49.description = "";
                listFirmwares49.fileName = -1;
                listFirmwares49.startAddrFirmware = 32768;
                listFirmwares49.startAddrCrc = 114688;
                listFirmwares49.endAddrCrc = 1048575;
                listFirmwares49.counter = 1;
                listFirmwares49.isAddInfo = false;
                this.listFirmwares.add(listFirmwares49);
                ListFirmwares listFirmwares50 = new ListFirmwares();
                listFirmwares50.name = "Images PU-28 GEN2";
                listFirmwares50.description = "";
                listFirmwares50.fileName = -1;
                listFirmwares50.startAddrFirmware = 49152;
                listFirmwares50.startAddrCrc = 114688;
                listFirmwares50.endAddrCrc = 1048575;
                listFirmwares50.counter = 1;
                listFirmwares50.isAddInfo = false;
                this.listFirmwares.add(listFirmwares50);
                ListFirmwares listFirmwares51 = new ListFirmwares();
                listFirmwares51.name = "Modem Autoterm (ECO), version 2.0.2.15";
                listFirmwares51.version = "2.0.2.15";
                listFirmwares51.description = "";
                listFirmwares51.fileName = -10;
                listFirmwares51.startAddrFirmware = 49152;
                listFirmwares51.startAddrCrc = 114688;
                listFirmwares51.endAddrCrc = 114694;
                listFirmwares51.counter = 1;
                listFirmwares51.isAddInfo = false;
                this.listFirmwares.add(listFirmwares51);
            }
            ListFirmwares listFirmwares52 = new ListFirmwares();
            listFirmwares52.name = "Images PU-28 GEN3 from file";
            listFirmwares52.description = "";
            listFirmwares52.fileName = 0;
            listFirmwares52.startAddrFirmware = 49152;
            listFirmwares52.startAddrCrc = 114688;
            listFirmwares52.endAddrCrc = 1048575;
            listFirmwares52.counter = 1;
            listFirmwares52.isAddInfo = true;
            this.listFirmwares.add(listFirmwares52);
            ListFirmwares listFirmwares53 = new ListFirmwares();
            listFirmwares53.name = "Images PU-28 CAN3 MAZ";
            listFirmwares53.description = "";
            listFirmwares53.fileName = -9;
            listFirmwares53.startAddrFirmware = 49152;
            listFirmwares53.startAddrCrc = 114688;
            listFirmwares53.endAddrCrc = 1048575;
            listFirmwares53.counter = 1;
            listFirmwares53.isAddInfo = true;
            this.listFirmwares.add(listFirmwares53);
            this.listFirmwarePanel.clear();
            for (int i7 = 0; i7 < this.listFirmwares.size(); i7++) {
                this.listFirmwarePanel.add(this.listFirmwares.get(i7).name);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void checkFile() {
        if (new File(Environment.getExternalStorageDirectory().toString() + "/Autoterm/").listFiles() == null) {
            File file = new File(Environment.getExternalStorageDirectory(), "Autoterm");
            boolean zExists = file.exists();
            if (!zExists) {
                zExists = file.mkdir();
            }
            if (zExists) {
                File file2 = new File(Environment.getExternalStorageDirectory() + "/Autoterm", "Panel");
                boolean zExists2 = file2.exists();
                if (!zExists2) {
                    zExists2 = file2.mkdir();
                }
                if (zExists2) {
                    File file3 = new File(Environment.getExternalStorageDirectory() + "/Autoterm/Panel", "Firmwares");
                    boolean zExists3 = file3.exists();
                    if (!zExists3) {
                        zExists3 = file3.mkdir();
                    }
                    if (zExists3) {
                        File file4 = new File(Environment.getExternalStorageDirectory() + "/Autoterm/Panel", "Images");
                        if (file4.exists()) {
                            return;
                        }
                        file4.mkdir();
                    }
                }
            }
        }
    }

    private void calcCrc(int i, int i2) {
        int i3 = this.startAddr;
        int i4 = 65535;
        if (i3 >= 0) {
            while (i3 < this.endAddr) {
                int i5 = (i3 < i || i3 > i2) ? this.PicMemory[i3] : 255;
                for (int i6 = 1; i6 <= 8; i6++) {
                    int i7 = i4 & 1;
                    i4 >>= 1;
                    if ((i5 & 1) != i7) {
                        i4 ^= 40961;
                    }
                    i5 >>= 1;
                }
                i3++;
            }
        }
        int i8 = this.endAddr - this.startAddr;
        byte[] bArr = this.PicMemory;
        bArr[i] = (byte) (i8 & 255);
        bArr[i + 1] = (byte) ((i8 >> 8) & 255);
        bArr[i + 2] = (byte) ((i8 >> 16) & 255);
        bArr[i + 3] = (byte) ((i8 >> 24) & 255);
        bArr[i + 4] = (byte) (i4 & 255);
        bArr[i + 5] = (byte) ((i4 >> 8) & 255);
        this.crcMain = i4;
        int[] iArr = this.version;
        int i9 = bArr[i + 6] & UByte.MAX_VALUE;
        iArr[0] = i9;
        iArr[1] = bArr[i + 7] & UByte.MAX_VALUE;
        iArr[2] = bArr[i + 8] & UByte.MAX_VALUE;
        iArr[3] = bArr[i + 9] & UByte.MAX_VALUE;
        this.typeFirmwareDevice = 1;
        if (i9 == 8) {
            this.typeFirmwareDevice = 0;
        }
        if (i9 == 126) {
            this.typeFirmwareDevice = 0;
        }
        if (i9 == 42) {
            this.typeFirmwareDevice = 0;
        }
        if (i9 == 255 || i9 == 0) {
            this.typeFirmwareDevice = -1;
        }
    }

    private void addInfo() {
        int i = this.endAddr - 1;
        while (true) {
            int i2 = this.startAddr;
            if (i >= i2) {
                byte[] bArr = this.PicMemory;
                bArr[i + 27] = bArr[i];
                i--;
            } else {
                byte[] bArr2 = this.PicMemory;
                bArr2[i2] = (byte) 0;
                bArr2[i2 + 1] = (byte) 27;
                bArr2[i2 + 2] = 0;
                byte b = (byte) 0;
                bArr2[i2 + 3] = b;
                byte b2 = (byte) 48;
                bArr2[i2 + 4] = b2;
                byte b3 = (byte) 0;
                bArr2[i2 + 5] = b3;
                byte b4 = (byte) 49;
                bArr2[i2 + 6] = b4;
                byte b5 = (byte) 0;
                bArr2[i2 + 7] = b5;
                byte b6 = (byte) 0;
                bArr2[i2 + 8] = b6;
                bArr2[i2 + 9] = 1;
                bArr2[i2 + 10] = b;
                bArr2[i2 + 11] = b2;
                bArr2[i2 + 12] = b3;
                bArr2[i2 + 13] = b4;
                bArr2[i2 + 14] = b5;
                bArr2[i2 + 15] = b6;
                bArr2[i2 + 16] = (byte) 0;
                bArr2[i2 + 17] = (byte) 0;
                bArr2[i2 + 18] = b5;
                bArr2[i2 + 19] = b6;
                int i3 = this.crcMain;
                bArr2[i2 + 20] = (byte) ((i3 >> 8) & 255);
                bArr2[i2 + 21] = (byte) (i3 & 255);
                int[] iArr = this.version;
                bArr2[i2 + 22] = (byte) iArr[0];
                bArr2[i2 + 23] = (byte) iArr[1];
                bArr2[i2 + 24] = (byte) iArr[2];
                bArr2[i2 + 25] = (byte) iArr[3];
                bArr2[i2 + 26] = (byte) this.typeFirmwareDevice;
                this.endAddr += 27;
                return;
            }
        }
    }

    private boolean readFile(String str) {
        try {
            InputStream inputStreamOpenInputStream = getContentResolver().openInputStream(this.uriFile);
            DataInputStream dataInputStream = new DataInputStream(inputStreamOpenInputStream);
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(dataInputStream));
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    downloadOneDataLine(line);
                } else {
                    bufferedReader.close();
                    dataInputStream.close();
                    inputStreamOpenInputStream.close();
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void readBin(InputStream inputStream) {
        try {
            int iAvailable = inputStream.available();
            byte[] bArr = new byte[iAvailable];
            inputStream.read(bArr);
            this.endAddr = this.startAddr + iAvailable;
            for (int i = 0; i < iAvailable; i++) {
                this.PicMemory[this.startAddr + i] = bArr[i];
            }
            inputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private int readBmp(InputStream inputStream) {
        int i = 0;
        try {
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            i = dataInputStream.read(this.PicMemory);
            dataInputStream.close();
            inputStream.close();
            return i;
        } catch (IOException e) {
            e.printStackTrace();
            return i;
        }
    }

    private int readBmpFile(int i) {
        int i2 = 0;
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(Environment.getExternalStorageDirectory().toString() + "/Autoterm/Panel/Images/" + i + ".bmp"));
            DataInputStream dataInputStream = new DataInputStream(fileInputStream);
            i2 = dataInputStream.read(this.PicMemory);
            dataInputStream.close();
            fileInputStream.close();
            return i2;
        } catch (IOException e) {
            e.printStackTrace();
            return i2;
        }
    }

    public static void verifyStoragePermissions(Activity activity) {
        if (ActivityCompat.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            ActivityCompat.requestPermissions(activity, PERMISSIONS_STORAGE, 1);
        }
    }

    private void downloadOneDataLine(String str) {
        int i = Integer.parseInt(str.substring(7, 9), 16);
        if (i == 4) {
            this.High_Addr = (Integer.parseInt(str.substring(9, 13), 16) << 16) & 134217727;
            return;
        }
        if (i == 0) {
            int i2 = Integer.parseInt(str.substring(3, 7), 16);
            if (this.startAddr == -1) {
                this.startAddr = this.High_Addr + i2;
            }
            int i3 = Integer.parseInt(str.substring(1, 3), 16);
            if (i3 > 0) {
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = this.High_Addr;
                    if (i5 + i2 + i4 > 262144) {
                        return;
                    }
                    int i6 = i4 * 2;
                    this.PicMemory[i5 + i2 + i4] = (byte) Integer.parseInt(str.substring(i6 + 9, i6 + 11), 16);
                    int i7 = this.endAddr;
                    int i8 = this.High_Addr;
                    if (i7 < i8 + i2 + i4) {
                        this.endAddr = i8 + i2 + i4;
                    }
                    if (this.startAddr > i8 + i2 + i4) {
                        this.startAddr = i8 + i2 + i4;
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void enableMainButtons(final boolean z) {
        runOnUiThread(new Runnable() { // from class: com.ddinform.advers.activities.update.ble.CheckUpdateActivity$$ExternalSyntheticLambda52
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m617x2343519f(z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$enableMainButtons$65$com-ddinform-advers-activities-update-ble-CheckUpdateActivity, reason: not valid java name */
    /* synthetic */ void m617x2343519f(boolean z) {
        TextView textView = (TextView) findViewById(R.id.btn_update);
        if (textView != null) {
            textView.setEnabled(z);
            if (z) {
                textView.setAlpha(1.0f);
            } else {
                textView.setAlpha(0.3f);
            }
        }
    }
}
