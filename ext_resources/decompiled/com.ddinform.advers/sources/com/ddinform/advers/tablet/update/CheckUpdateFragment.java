package com.ddinform.advers.tablet.update;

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
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SeekBar;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.ddinform.advers.R;
import com.ddinform.advers.activities.timers.DragonflyTimersSender;
import com.ddinform.advers.bluetooth.Devices;
import com.ddinform.advers.bluetooth.Terminal;
import com.ddinform.advers.utils.domain.Intents;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CheckUpdateFragment extends Fragment {
    public static final String BROADCAST_ACTION = "com.ddinform.advers.tablet.update.CheckUpdateFragment";
    private static final String DESCRIPTION = "description";
    private static final String ICON = "icon";
    private static final String[] PERMISSIONS_STORAGE = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
    private static final int REQUEST_EXTERNAL_STORAGE = 1;
    private static final String TAG = "CheckUpdateFragment";
    private static final String TIME = "time";
    private static final String TITLE = "catname";
    public static boolean isAction;
    private int High_Addr;
    int[] IMAGES;
    final int[] IMAGES_1;
    final int[] IMAGES_2;
    private byte[] PicMemory;
    Activity activity;
    SimpleAdapter adapterListPanel;
    BroadcastReceiver br;
    BroadcastReceiver broad_rec;
    int crcMain;
    private byte[] dataMemory;
    int deviceType;
    Devices devices;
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
    View rootView;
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

    static /* synthetic */ boolean lambda$onViewCreated$0(View view, MotionEvent motionEvent) {
        return true;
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_update, viewGroup, false);
        this.rootView = viewInflate;
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        int[] intArray;
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            intArray = arguments.getIntArray(Intents.INTENT_RX_UPDATE_ARRAY);
            this.typeDevice = arguments.getInt(Intents.INTENT_TYPE_DEVICE);
            this.versionPanel = arguments.getString("VERSION_PANEL");
            this.versionHeater = arguments.getString("VERSION_HEATER");
        } else {
            intArray = null;
        }
        if (intArray == null) {
            this.activity.getWindow().addFlags(Integer.MIN_VALUE);
            this.activity.getWindow().setStatusBarColor(ContextCompat.getColor(this.activity, R.color.background_light_start));
            this.activity.getWindow().setNavigationBarColor(ContextCompat.getColor(this.activity, R.color.background_light_start));
            if (Build.VERSION.SDK_INT >= 26 && ContextCompat.getColor(this.activity, R.color.background_light_start) != -16777216) {
                this.activity.getWindow().getDecorView().setSystemUiVisibility(16);
            }
            this.activity.getWindow().addFlags(128);
            setBroadcast();
            this.PicMemory = new byte[262144];
            for (int i = 0; i < 262144; i++) {
                this.PicMemory[i] = -1;
            }
            this.imageMemory = new byte[524288];
            this.dataMemory = new byte[2097152];
            this.adapterListPanel = null;
            this.text_updateInfo1 = (TextView) this.rootView.findViewById(R.id.text_updateInfo1_fragment_update);
            this.text_updateInfo2 = (TextView) this.rootView.findViewById(R.id.text_updateInfo2_fragment_update);
            this.text_updateInfo3 = (TextView) this.rootView.findViewById(R.id.text_updateInfo3_fragment_update);
            this.text_updateInfo = (TextView) this.rootView.findViewById(R.id.text_updateInfo_fragment_update);
            SeekBar seekBar = (SeekBar) this.rootView.findViewById(R.id.seek_updateInfo_fragment_update);
            this.seek_updateInfo = seekBar;
            seekBar.setOnTouchListener(new View.OnTouchListener() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda19
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                    return CheckUpdateFragment.lambda$onViewCreated$0(view2, motionEvent);
                }
            });
            setHandler();
            checkFile();
            listFile();
            viewListPanel();
            ((Button) this.rootView.findViewById(R.id.btn_update_fragment_update)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda20
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    this.f$0.m1042xd8af9fd2(view2);
                }
            });
        } else {
            setUpdate(intArray);
            FragmentTransaction fragmentTransactionBeginTransaction = getFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left);
            fragmentTransactionBeginTransaction.remove(this);
            fragmentTransactionBeginTransaction.setTransition(8194);
            fragmentTransactionBeginTransaction.commit();
        }
        ((ImageButton) this.rootView.findViewById(R.id.icon_back_fragment_update)).setOnClickListener(new View.OnClickListener() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.f$0.m1043x203f513(view2);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$1$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1042xd8af9fd2(View view) {
        onClickUpdate();
    }

    /* JADX INFO: renamed from: lambda$onViewCreated$2$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1043x203f513(View view) {
        onClickCancel();
    }

    public CheckUpdateFragment(Activity activity) {
        int[] iArr = {R.raw.gd_im_0, R.raw.gd_im_1, R.raw.gd_im_2, R.raw.gd_im_3, R.raw.gd_im_4, R.raw.gd_im_5, R.raw.gd_im_6, R.raw.gd_im_7, R.raw.gd_im_8, R.raw.gd_im_9, R.raw.gd_im_10, R.raw.gd_im_11, R.raw.gd_im_12, R.raw.gd_im_13, R.raw.gd_im_14, R.raw.gd_im_15, R.raw.gd_im_16, R.raw.gd_im_17, R.raw.gd_im_18, R.raw.gd_im_19, R.raw.gd_im_20, R.raw.gd_im_21, R.raw.gd_im_22, R.raw.gd_im_23, R.raw.gd_im_24, R.raw.gd_im_25, R.raw.gd_im_26, R.raw.gd_im_27, R.raw.gd_im_28, R.raw.gd_im_29, R.raw.gd_im_30, R.raw.gd_im_31, R.raw.gd_im_32, R.raw.gd_im_33, R.raw.gd_im_34, R.raw.gd_im_35, R.raw.gd_im_36, R.raw.gd_im_37, R.raw.gd_im_38, R.raw.gd_im_39, R.raw.gd_im_40, R.raw.gd_im_41, R.raw.gd_im_42, R.raw.gd_im_43, R.raw.gd_im_44, R.raw.gd_im_45, R.raw.gd_im_46, R.raw.gd_im_47, R.raw.gd_im_48, R.raw.gd_im_49, R.raw.gd_im_50, R.raw.gd_im_51, R.raw.gd_im_52, R.raw.gd_im_53, R.raw.gd_im_54, R.raw.gd_im_55, R.raw.gd_im_56, R.raw.gd_im_57, R.raw.gd_im_58, R.raw.gd_im_59, R.raw.gd_im_60, R.raw.gd_im_61, R.raw.gd_im_62, R.raw.gd_im_63, R.raw.gd_im_64, R.raw.gd_im_65, R.raw.gd_im_66, R.raw.gd_im_67, R.raw.gd_im_68, R.raw.gd_im_69, R.raw.gd_im_70, R.raw.gd_im_71, R.raw.gd_im_72, R.raw.gd_im_73, R.raw.gd_im_74, R.raw.gd_im_75, R.raw.gd_im_76, R.raw.gd_im_77, R.raw.gd_im_78, R.raw.gd_im_79, R.raw.gd_im_80, R.raw.gd_im_81, R.raw.gd_im_82, R.raw.gd_im_83, R.raw.gd_im_84, R.raw.gd_im_85, R.raw.gd_im_86, R.raw.gd_im_87, R.raw.gd_im_88, R.raw.gd_im_89, R.raw.gd_im_90, R.raw.gd_im_91, R.raw.gd_im_92, R.raw.gd_im_93, R.raw.gd_im_94, R.raw.gd_im_95, R.raw.gd_im_96, R.raw.gd_im_97, R.raw.gd_im_98, R.raw.gd_im_99, R.raw.gd_im_100, R.raw.gd_im_101, R.raw.gd_im_102, R.raw.gd_im_103, R.raw.gd_im_104, R.raw.gd_im_105, R.raw.gd_im_106, R.raw.gd_im_107, R.raw.gd_im_108, R.raw.gd_im_109, R.raw.gd_im_110, R.raw.gd_im_111, R.raw.gd_im_112, R.raw.gd_im_113, R.raw.gd_im_114, R.raw.gd_im_115, R.raw.gd_im_116, R.raw.gd_im_117, R.raw.gd_im_118, R.raw.gd_im_119};
        this.IMAGES_2 = iArr;
        this.IMAGES_1 = new int[]{R.raw.st_im_0, R.raw.gd_im_1, R.raw.st_im_2, R.raw.st_im_3, R.raw.st_im_4, R.raw.st_im_5, R.raw.st_im_6, R.raw.st_im_7, R.raw.st_im_8, R.raw.st_im_9, R.raw.st_im_10, R.raw.st_im_11, R.raw.st_im_12, R.raw.st_im_13, R.raw.st_im_14, R.raw.st_im_15, R.raw.st_im_16, R.raw.st_im_17, R.raw.st_im_18, R.raw.st_im_19, R.raw.st_im_20, R.raw.st_im_21, R.raw.st_im_22, R.raw.st_im_23, R.raw.st_im_24, R.raw.st_im_25, R.raw.st_im_26, R.raw.st_im_27, R.raw.st_im_28, R.raw.st_im_29, R.raw.st_im_30, R.raw.st_im_31, R.raw.st_im_32, R.raw.st_im_33, R.raw.st_im_34, R.raw.st_im_35, R.raw.st_im_36, R.raw.st_im_37, R.raw.st_im_38, R.raw.st_im_39, R.raw.st_im_40, R.raw.st_im_41, R.raw.st_im_42, R.raw.st_im_43, R.raw.st_im_44, R.raw.st_im_45, R.raw.st_im_46, R.raw.st_im_47, R.raw.st_im_48, R.raw.st_im_49, R.raw.st_im_50, R.raw.st_im_51, R.raw.st_im_52, R.raw.st_im_53, R.raw.st_im_54, R.raw.st_im_55, R.raw.st_im_56, R.raw.st_im_57, R.raw.st_im_58, R.raw.st_im_59, R.raw.st_im_60, R.raw.st_im_61, R.raw.st_im_62, R.raw.st_im_63, R.raw.st_im_64, R.raw.st_im_65, R.raw.st_im_66, R.raw.st_im_67, R.raw.st_im_68, R.raw.st_im_69, R.raw.st_im_70, R.raw.st_im_71, R.raw.st_im_72, R.raw.st_im_73, R.raw.st_im_74, R.raw.st_im_75, R.raw.st_im_76, R.raw.st_im_77, R.raw.st_im_78, R.raw.st_im_79, R.raw.st_im_80, R.raw.st_im_81, R.raw.st_im_82, R.raw.st_im_83, R.raw.st_im_84, R.raw.st_im_85, R.raw.st_im_86, R.raw.st_im_87, R.raw.st_im_88, R.raw.st_im_89, R.raw.st_im_90};
        this.IMAGES = iArr;
        this.palitra = new Palitra[65536];
        this.activity = activity;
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

    /* JADX INFO: renamed from: com.ddinform.advers.tablet.update.CheckUpdateFragment$1, reason: invalid class name */
    class AnonymousClass1 extends TimerTask {
        AnonymousClass1() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (CheckUpdateFragment.isAction) {
                if (CheckUpdateFragment.this.text_updateInfo1 != null) {
                    if (Terminal.connected == Terminal.Connected.True) {
                        CheckUpdateFragment.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$1$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m1045x9d0af945();
                            }
                        });
                    } else {
                        CheckUpdateFragment.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$1$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m1046xc29f0246();
                            }
                        });
                    }
                }
                if (CheckUpdateFragment.this.updateProgress > CheckUpdateFragment.this.posUpdateProgress) {
                    CheckUpdateFragment checkUpdateFragment = CheckUpdateFragment.this;
                    checkUpdateFragment.posUpdateProgress = checkUpdateFragment.updateProgress;
                    CheckUpdateFragment.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$1$$ExternalSyntheticLambda2
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m1047xe8330b47();
                        }
                    });
                } else if (CheckUpdateFragment.this.updateProgress == 0) {
                    CheckUpdateFragment checkUpdateFragment2 = CheckUpdateFragment.this;
                    checkUpdateFragment2.posUpdateProgress = checkUpdateFragment2.updateProgress;
                    CheckUpdateFragment.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$1$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m1048xdc71448();
                        }
                    });
                }
            }
        }

        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-tablet-update-CheckUpdateFragment$1, reason: not valid java name */
        /* synthetic */ void m1045x9d0af945() {
            CheckUpdateFragment.this.text_updateInfo1.setText(CheckUpdateFragment.this.getString(R.string.update_connected));
        }

        /* JADX INFO: renamed from: lambda$run$1$com-ddinform-advers-tablet-update-CheckUpdateFragment$1, reason: not valid java name */
        /* synthetic */ void m1046xc29f0246() {
            CheckUpdateFragment.this.text_updateInfo1.setText(CheckUpdateFragment.this.getString(R.string.update_disconnected));
        }

        /* JADX INFO: renamed from: lambda$run$2$com-ddinform-advers-tablet-update-CheckUpdateFragment$1, reason: not valid java name */
        /* synthetic */ void m1047xe8330b47() {
            CheckUpdateFragment.this.seek_updateInfo.setProgress(CheckUpdateFragment.this.posUpdateProgress);
            CheckUpdateFragment.this.text_updateInfo.setText(CheckUpdateFragment.this.posUpdateProgress + "%");
        }

        /* JADX INFO: renamed from: lambda$run$3$com-ddinform-advers-tablet-update-CheckUpdateFragment$1, reason: not valid java name */
        /* synthetic */ void m1048xdc71448() {
            CheckUpdateFragment.this.seek_updateInfo.setProgress(CheckUpdateFragment.this.posUpdateProgress);
            CheckUpdateFragment.this.text_updateInfo.setText(CheckUpdateFragment.this.posUpdateProgress + "%");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        isAction = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        isAction = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        BroadcastReceiver broadcastReceiver = this.br;
        if (broadcastReceiver != null) {
            this.activity.unregisterReceiver(broadcastReceiver);
        }
        BroadcastReceiver broadcastReceiver2 = this.broad_rec;
        if (broadcastReceiver2 != null) {
            this.activity.unregisterReceiver(broadcastReceiver2);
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
        getActivity().getSupportFragmentManager().beginTransaction().remove(this).commit();
    }

    public void sendByte(final int i, final int i2) {
        new Thread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda54
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1044xbd6f823a(i2, i);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$sendByte$3$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1044xbd6f823a(int i, int i2) {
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
                    Log.i(TAG, "data[" + i6 + "]: " + Integer.toHexString(bArr[i6 + 4]));
                }
            }
        }
        bArr[0] = -90;
        bArr[1] = 0;
        bArr[2] = 0;
        bArr[3] = 0;
        Terminal.sendArray(bArr, TAG);
    }

    public void downloadModem(String str) {
        if (this.text_updateInfo2 == null || this.text_updateInfo3 == null) {
            return;
        }
        enableMainButtons(false);
        readBin(getResources().openRawResource(R.raw.modem_2_0_2_14));
        calcCrc(this.listFirmwares.get(this.positionListFirmwares).startAddrCrc, this.listFirmwares.get(this.positionListFirmwares).endAddrCrc);
        this.text_updateInfo3.setText(((((("" + String.format("%02X", Integer.valueOf(this.PicMemory[this.listFirmwares.get(this.positionListFirmwares).startAddrCrc] & UByte.MAX_VALUE))) + String.format("%02X", Integer.valueOf(this.PicMemory[this.listFirmwares.get(this.positionListFirmwares).startAddrCrc + 1] & UByte.MAX_VALUE))) + String.format("%02X", Integer.valueOf(this.PicMemory[this.listFirmwares.get(this.positionListFirmwares).startAddrCrc + 2] & UByte.MAX_VALUE))) + String.format("%02X", Integer.valueOf(this.PicMemory[this.listFirmwares.get(this.positionListFirmwares).startAddrCrc + 3] & UByte.MAX_VALUE))) + String.format("%02X", Integer.valueOf(this.PicMemory[this.listFirmwares.get(this.positionListFirmwares).startAddrCrc + 4] & UByte.MAX_VALUE))) + String.format("%02X", Integer.valueOf(this.PicMemory[this.listFirmwares.get(this.positionListFirmwares).startAddrCrc + 5] & UByte.MAX_VALUE)));
        Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent.putExtra(Intents.INTENT_MODEM_NEW_VERSION, str);
        intent.putExtra(Intents.INTENT_MODEM_ENTER_BOOT, true);
        this.activity.sendBroadcast(intent);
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

    /* JADX INFO: renamed from: com.ddinform.advers.tablet.update.CheckUpdateFragment$2, reason: invalid class name */
    class AnonymousClass2 extends TimerTask {
        final /* synthetic */ long val$time;
        final /* synthetic */ String val$version;

        AnonymousClass2(String str, long j) {
            this.val$version = str;
            this.val$time = j;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Log.i(CheckUpdateFragment.TAG, "version_sv_modem:" + CheckUpdateFragment.this.versionModem);
            if (CheckUpdateFragment.this.versionModem != null) {
                if (!CheckUpdateFragment.this.versionModem.contains(".")) {
                    try {
                        int i = Integer.parseInt(CheckUpdateFragment.this.versionModem.trim());
                        CheckUpdateFragment checkUpdateFragment = CheckUpdateFragment.this;
                        checkUpdateFragment.updateProgress = (i * 100) / ((checkUpdateFragment.endAddr - CheckUpdateFragment.this.startAddr) / 16);
                        CheckUpdateFragment.this.stateModem = 1;
                    } catch (NumberFormatException e) {
                        System.out.println("NumberFormatException: " + e.getMessage());
                    }
                    if (CheckUpdateFragment.this.updateProgress == 0) {
                        CheckUpdateFragment.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$2$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m1049x9d0af946();
                            }
                        });
                    } else if (CheckUpdateFragment.this.updateProgress < 100) {
                        Activity activity = CheckUpdateFragment.this.activity;
                        final String str = this.val$version;
                        activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$2$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m1050xc29f0247(str);
                            }
                        });
                    } else {
                        CheckUpdateFragment.this.stateModem = 2;
                        CheckUpdateFragment.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$2$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m1051xe8330b48();
                            }
                        });
                        CheckUpdateFragment.this.enableMainButtons(true);
                        CheckUpdateFragment.this.modemTimer.cancel();
                    }
                } else {
                    Activity activity2 = CheckUpdateFragment.this.activity;
                    final String str2 = this.val$version;
                    activity2.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$2$$ExternalSyntheticLambda3
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m1052xdc71449(str2);
                        }
                    });
                    if (CheckUpdateFragment.this.stateModem == 1) {
                        CheckUpdateFragment.this.stateModem = 2;
                        CheckUpdateFragment.this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$2$$ExternalSyntheticLambda4
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m1053x335b1d4a();
                            }
                        });
                        CheckUpdateFragment.this.enableMainButtons(true);
                        CheckUpdateFragment.this.modemTimer.cancel();
                    }
                }
            }
            if (System.currentTimeMillis() - this.val$time > 300000) {
                CheckUpdateFragment.this.enableMainButtons(true);
                CheckUpdateFragment.this.modemTimer.cancel();
            }
        }

        /* JADX INFO: renamed from: lambda$run$0$com-ddinform-advers-tablet-update-CheckUpdateFragment$2, reason: not valid java name */
        /* synthetic */ void m1049x9d0af946() {
            CheckUpdateFragment.this.text_updateInfo2.setText(CheckUpdateFragment.this.getString(R.string.update_waiting_bootloader));
        }

        /* JADX INFO: renamed from: lambda$run$1$com-ddinform-advers-tablet-update-CheckUpdateFragment$2, reason: not valid java name */
        /* synthetic */ void m1050xc29f0247(String str) {
            CheckUpdateFragment.this.text_updateInfo2.setText(CheckUpdateFragment.this.getString(R.string.update_download_firmware) + str);
        }

        /* JADX INFO: renamed from: lambda$run$2$com-ddinform-advers-tablet-update-CheckUpdateFragment$2, reason: not valid java name */
        /* synthetic */ void m1051xe8330b48() {
            CheckUpdateFragment.this.text_updateInfo2.setText(CheckUpdateFragment.this.getString(R.string.update_upgraded));
            CheckUpdateFragment.this.updateProgress = 0;
        }

        /* JADX INFO: renamed from: lambda$run$3$com-ddinform-advers-tablet-update-CheckUpdateFragment$2, reason: not valid java name */
        /* synthetic */ void m1052xdc71449(String str) {
            CheckUpdateFragment.this.text_updateInfo2.setText(CheckUpdateFragment.this.getString(R.string.update_download_firmware) + str);
            CheckUpdateFragment.this.updateProgress = 0;
        }

        /* JADX INFO: renamed from: lambda$run$4$com-ddinform-advers-tablet-update-CheckUpdateFragment$2, reason: not valid java name */
        /* synthetic */ void m1053x335b1d4a() {
            CheckUpdateFragment.this.text_updateInfo2.setText(CheckUpdateFragment.this.getString(R.string.update_upgraded));
            CheckUpdateFragment.this.updateProgress = 0;
        }
    }

    public void downloadImages(int i, final boolean z) {
        if (this.text_updateInfo2 == null || this.text_updateInfo3 == null) {
            return;
        }
        new Thread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1027x135035ee(z);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$downloadImages$7$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1027x135035ee(boolean z) {
        byte[] bArr = new byte[20];
        enableMainButtons(false);
        this.isPacketOk = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (System.currentTimeMillis() - jCurrentTimeMillis < 3000 && !this.isPacketOk) {
        }
        if (!this.isPacketOk) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda42
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1024x9753362b();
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
        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda44
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1025xc0a78b6c();
            }
        });
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        while (System.currentTimeMillis() - jCurrentTimeMillis3 < 30000 && !this.isPacketOk) {
        }
        if (this.isPacketOk) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda45
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1026xe9fbe0ad();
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

    /* JADX INFO: renamed from: lambda$downloadImages$4$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1024x9753362b() {
        this.text_updateInfo2.setText("enter to bootloader");
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImages$5$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1025xc0a78b6c() {
        this.text_updateInfo2.setText("wait bootloader");
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImages$6$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1026xe9fbe0ad() {
        this.text_updateInfo3.setText("version bootloader: " + this.versionBootloader);
        this.updateProgress = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v29 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19, types: [int] */
    /* JADX WARN: Type inference failed for: r12v37 */
    /* JADX WARN: Type inference failed for: r12v38 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [int] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v7, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean] */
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
        ?? r13;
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
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda46
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1030x3e876141(i6);
                }
            });
            char c7 = 4;
            char c8 = c;
            if (readBmp(getResources().openRawResource(this.IMAGES[i6])) == 0) {
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda47
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m1031x67dbb682();
                    }
                });
                b3 = z ? 1 : 0;
                b4 = b;
                c6 = 4;
                break;
            }
            byte[] bArr3 = this.PicMemory;
            char c9 = c2;
            char c10 = c3;
            int i7 = (bArr3[c4] & b2) + ((bArr3[c5] & b2) << i2);
            int i8 = (bArr3[c10] & b2) + ((bArr3[c9] & b2) << i2);
            int i9 = z ? 1 : 0;
            for (int i10 = i7 - 1; i10 >= 0; i10--) {
                int i11 = i8 - 1;
                while (i11 >= 0) {
                    char c11 = c4;
                    byte[] bArr4 = this.PicMemory;
                    char c12 = c5;
                    int i12 = (i11 * i7 * 3) + (i10 * 3) + ((i7 % 4) * i11) + (bArr4[10] & b2);
                    byte[] bArr5 = this.imageMemory;
                    bArr5[i9] = bArr4[i12 + 2];
                    int i13 = i9 + 2;
                    bArr5[i9 + 1] = bArr4[i12 + 1];
                    i9 += 3;
                    bArr5[i13] = bArr4[i12];
                    i11--;
                    c4 = c11;
                    c5 = c12;
                }
            }
            char c13 = c4;
            char c14 = c5;
            int i14 = i7 * i8 * b;
            Log.i(TAG, "image: " + i6);
            Log.i(TAG, "len image: " + i14);
            int i15 = z ? 1 : 0;
            int i16 = i15 == true ? 1 : 0;
            while (true) {
                if (i15 >= i14) {
                    b4 = b;
                    break;
                }
                this.dataMemory[i16] = this.imageMemory[i15];
                int i17 = z ? 1 : 0;
                while (true) {
                    if (i17 >= b2) {
                        b4 = b;
                        break;
                    }
                    b4 = b;
                    if (this.imageMemory[i15] != this.dataMemory[i16]) {
                        break;
                    }
                    i17++;
                    i15++;
                    if (i15 >= i14) {
                        break;
                    } else {
                        b = b4;
                    }
                }
                this.dataMemory[i16 + 1] = (byte) i17;
                i16 += 2;
                if (i15 >= i14) {
                    break;
                } else {
                    b = b4;
                }
            }
            Log.i(TAG, "len data: " + i16);
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda48
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1028x7810132();
                }
            });
            bArr[z ? 1 : 0] = -73;
            bArr[1] = (byte) (i16 & 255);
            bArr[2] = (byte) ((i16 >> 8) & b2);
            bArr[b4] = (byte) ((i16 >> 16) & b2);
            byte[] bArr6 = this.PicMemory;
            bArr[4] = bArr6[c13];
            bArr[5] = bArr6[c14];
            bArr[6] = bArr6[c10];
            bArr[7] = bArr6[c9];
            bArr[i2] = (byte) (i14 & 255);
            bArr[9] = (byte) ((i14 >> 8) & b2);
            bArr[10] = (byte) ((i14 >> 16) & b2);
            bArr[c8] = (byte) i6;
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
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda49
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m1029x30d55673(i6);
                    }
                });
                this.needAddress = -1;
                int i18 = i * 2;
                int i19 = z ? 1 : 0;
                ?? r11 = i19 == true ? 1 : 0;
                ?? r3 = z;
                while (true) {
                    if (i19 < i14) {
                        bArr[r3] = -75;
                        bArr[1] = (byte) (i19 & 255);
                        bArr[2] = (byte) ((i19 >> 8) & b2);
                        bArr[b4] = (byte) ((i19 >> 16) & b2);
                        ?? r12 = r3;
                        ?? r14 = r12;
                        ?? r15 = r12;
                        while (r15 < 15) {
                            ?? r16 = i19 + r15;
                            if (r16 >= i14) {
                                bArr[r15 + 4] = -1;
                            } else {
                                bArr[r15 + 4] = this.imageMemory[r16];
                            }
                            int i20 = r14 + bArr[r15 + 4];
                            c7 = c7;
                            r15++;
                            r14 = i20;
                        }
                        c6 = c7;
                        bArr[c14] = (byte) (r14 & 255);
                        int i21 = (r11 == true ? 1 : 0) + 1;
                        if (i21 >= this.listFirmwares.get(this.positionListFirmwares).counter) {
                            i19 += 15;
                            r13 = r3;
                        } else {
                            r13 = i21;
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
                        if (this.needAddress != -1) {
                            Log.i(TAG, "change address from: " + (i22 == true ? 1 : 0) + " to: " + this.needAddress);
                            int i23 = this.needAddress;
                            this.needAddress = -1;
                            i19 = i23;
                        } else {
                            i19 = i22 == true ? 1 : 0;
                        }
                        r11 = r13;
                    } else {
                        i3 = i6;
                        c6 = c7;
                        this.isPacketOk = r3;
                        long jCurrentTimeMillis4 = System.currentTimeMillis();
                        while (System.currentTimeMillis() - jCurrentTimeMillis4 < 30000 && !this.isPacketOk) {
                        }
                        if (this.isPacketOk) {
                            i19 = this.needAddress;
                            if (i19 == -1) {
                                break;
                            }
                            Log.i(TAG, "change address from end to: " + this.needAddress);
                        } else {
                            continue;
                        }
                    }
                    c7 = c6;
                    i6 = i3;
                    r3 = 0;
                    b2 = UByte.MAX_VALUE;
                    r11 = r11;
                }
            } else {
                i3 = i6;
                c6 = 4;
            }
            i6 = i3 + 1;
            if (i6 >= this.IMAGES.length) {
                b3 = 0;
                break;
            }
            c = c8;
            c2 = c9;
            c3 = c10;
            b = b4;
            c4 = c13;
            c5 = c14;
            z = false;
            i2 = 8;
            b2 = UByte.MAX_VALUE;
        }
        bArr[b3] = b4;
        bArr[1] = -86;
        bArr[2] = b3;
        bArr[b4] = b3;
        bArr[c6] = b3;
        Terminal.sendArray(bArr, TAG);
    }

    /* JADX INFO: renamed from: lambda$downloadImagesSimple$8$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1030x3e876141(int i) {
        this.text_updateInfo2.setText("open file: " + i);
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesSimple$9$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1031x67dbb682() {
        this.text_updateInfo2.setText("complete");
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesSimple$10$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1028x7810132() {
        this.text_updateInfo2.setText("clear memory");
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesSimple$11$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1029x30d55673(int i) {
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
        new Thread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda23
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1040x696656dd(z, i);
            }
        }).start();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0316  */
    /* JADX WARN: Code duplicated, block: B:104:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:105:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:108:0x03c7  */
    /* JADX WARN: Code duplicated, block: B:110:0x03e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:113:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:116:0x03f0 A[EDGE_INSN: B:116:0x03f0->B:119:0x041b BREAK  A[LOOP:17: B:112:0x03e4->B:118:0x0418]] */
    /* JADX WARN: Code duplicated, block: B:117:0x040b A[EDGE_INSN: B:117:0x040b->B:119:0x041b BREAK  A[LOOP:17: B:112:0x03e4->B:118:0x0418]] */
    /* JADX WARN: Code duplicated, block: B:118:0x0418 A[LOOP:17: B:112:0x03e4->B:118:0x0418, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:120:0x0421  */
    /* JADX WARN: Code duplicated, block: B:122:0x0427  */
    /* JADX WARN: Code duplicated, block: B:124:0x042b  */
    /* JADX WARN: Code duplicated, block: B:127:0x0435 A[EDGE_INSN: B:127:0x0435->B:131:0x0466 BREAK  A[LOOP:18: B:123:0x0429->B:129:0x045f]] */
    /* JADX WARN: Code duplicated, block: B:128:0x0450 A[EDGE_INSN: B:128:0x0450->B:131:0x0466 BREAK  A[LOOP:18: B:123:0x0429->B:129:0x045f]] */
    /* JADX WARN: Code duplicated, block: B:129:0x045f A[LOOP:18: B:123:0x0429->B:129:0x045f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:132:0x0469  */
    /* JADX WARN: Code duplicated, block: B:136:0x0478  */
    /* JADX WARN: Code duplicated, block: B:138:0x047c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0486  */
    /* JADX WARN: Code duplicated, block: B:142:0x049f  */
    /* JADX WARN: Code duplicated, block: B:143:0x04ac A[LOOP:19: B:137:0x047a->B:143:0x04ac, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:227:0x04af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x02f8 A[EDGE_INSN: B:234:0x02f8->B:96:0x02f8 BREAK  A[LOOP:13: B:81:0x02b4->B:95:0x02f3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x02f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:0x02e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:245:0x03ee A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x0433 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x0484 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x026d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0271 A[LOOP:12: B:77:0x026f->B:78:0x0271, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:84:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:86:0x02db  */
    /* JADX WARN: Code duplicated, block: B:90:0x02e7 A[EDGE_INSN: B:90:0x02e7->B:92:0x02ef BREAK  A[LOOP:14: B:85:0x02d9->B:91:0x02ea]] */
    /* JADX WARN: Code duplicated, block: B:91:0x02ea A[LOOP:14: B:85:0x02d9->B:91:0x02ea, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:98:0x02fe A[LOOP:15: B:97:0x02fc->B:98:0x02fe, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: lambda$downloadImagesWithCompression$20$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1040x696656dd(boolean z, int i) {
        boolean z2;
        long j;
        char c;
        int i2;
        char c2;
        byte b;
        byte b2;
        byte b3;
        int i3;
        byte b4;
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
        byte b5;
        int i13;
        byte b6;
        int i14;
        int i15;
        int i16;
        boolean z3;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        byte[] bArr2 = new byte[20];
        byte b7 = 0;
        enableMainButtons(false);
        long j2 = 50;
        char c3 = 4;
        byte b8 = 3;
        byte b9 = 2;
        byte b10 = 1;
        if (!this.isPacketOk) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda10
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1032xbad8ae80();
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
            this.activity.sendBroadcast(intent);
            while (System.currentTimeMillis() - System.currentTimeMillis() < 2000) {
            }
            this.activity.sendBroadcast(intent);
            while (System.currentTimeMillis() - System.currentTimeMillis() < 3000) {
            }
            this.activity.sendBroadcast(intent);
        }
        if (this.isPacketOk) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda21
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1033xe42d03c1();
                }
            });
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda32
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1034xd815902();
                }
            });
            byte b11 = UByte.MAX_VALUE;
            int length = !z ? this.IMAGES.length : 255;
            int i25 = 0;
            int i26 = 0;
            int i27 = 0;
            while (true) {
                j = j2;
                c = 18;
                i2 = 8;
                if (i25 < length) {
                    if (z) {
                        c2 = c3;
                        b = b8;
                        int bmpFile = readBmpFile(i25);
                        b3 = b9;
                        Log.i(TAG, "readBmpFile-" + i25 + ", len:" + bmpFile);
                        if (bmpFile == 0) {
                            b2 = b7;
                            i2 = 8;
                            break;
                        }
                    } else {
                        c2 = c3;
                        b = b8;
                        if (readBmp(getResources().openRawResource(this.IMAGES[i25])) != 0) {
                            b3 = b9;
                        }
                    }
                    byte[] bArr3 = this.PicMemory;
                    int i28 = (bArr3[18] & UByte.MAX_VALUE) + ((bArr3[19] & UByte.MAX_VALUE) << 8);
                    int i29 = (bArr3[22] & UByte.MAX_VALUE) + ((bArr3[23] & UByte.MAX_VALUE) << 8);
                    byte b12 = bArr3[10];
                    i26 += (i28 * i29 * 3) + 11;
                    int i30 = i28 - 1;
                    int i31 = b7;
                    byte b13 = b7;
                    while (i30 >= 0) {
                        int i32 = i29 - 1;
                        byte b14 = b13;
                        int i33 = i31;
                        while (i32 >= 0) {
                            int i34 = i2;
                            byte[] bArr4 = this.PicMemory;
                            byte b15 = b14;
                            int i35 = (i32 * i28 * 3) + (i30 * 3) + ((i28 % 4) * i32) + (bArr4[10] & UByte.MAX_VALUE);
                            byte[] bArr5 = this.imageMemory;
                            bArr5[i33] = bArr4[i35 + 2];
                            bArr5[i33 + 1] = bArr4[i35 + 1];
                            bArr5[i33 + 2] = bArr4[i35];
                            i32--;
                            i2 = i34;
                            b14 = b15 == true ? 1 : 0;
                            i33 += 3;
                        }
                        i30--;
                        b13 = b14;
                        i31 = i33;
                    }
                    byte b16 = b13;
                    for (int i36 = b13; i36 < i31; i36 += 3) {
                        byte[] bArr6 = this.imageMemory;
                        int i37 = (bArr6[i36] & UByte.MAX_VALUE) + ((bArr6[i36 + 1] & UByte.MAX_VALUE) << 8) + ((bArr6[i36 + 2] & UByte.MAX_VALUE) << 16);
                        int i38 = b16 == true ? 1 : 0;
                        while (true) {
                            if (i38 >= i27) {
                                Palitra[] palitraArr = this.palitra;
                                if (i27 >= palitraArr.length) {
                                    break;
                                }
                                palitraArr[i27] = new Palitra(i37, 1);
                                i27++;
                                break;
                            }
                            if (this.palitra[i38].color == i37) {
                                this.palitra[i38].count++;
                                break;
                            }
                            i38++;
                        }
                    }
                    if (length > 0) {
                        this.updateProgress = Math.round((i25 * 100) / length);
                    }
                    i25++;
                    j2 = j;
                    c3 = c2;
                    b8 = b;
                    b9 = b3;
                    b7 = b16 == true ? 1 : 0;
                } else {
                    c2 = c3;
                    b = b8;
                }
                b3 = b9;
                b2 = b7;
                break;
            }
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda43
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1035x36d5ae43();
                }
            });
            bubbleSorterMaxToMin(i27);
            int i39 = b2;
            int i40 = i39;
            while (i39 < i27) {
                byte[] bArr7 = this.dataMemory;
                int i41 = (i40 == true ? 1 : 0) + 1;
                bArr7[i40 == true ? 1 : 0] = (byte) (this.palitra[i39].color & 255);
                byte[] bArr8 = this.dataMemory;
                int i42 = (i40 == true ? 1 : 0) + 2;
                bArr8[i41] = (byte) ((this.palitra[i39].color >> 8) & 255);
                byte[] bArr9 = this.dataMemory;
                i40 = (i40 == true ? 1 : 0) + 3;
                bArr9[i42] = (byte) ((this.palitra[i39].color >> 16) & 255);
                i39++;
            }
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda50
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1036x602a0384();
                }
            });
            int i43 = b2;
            int i44 = i43;
            while (i43 < length) {
                if (z) {
                    if (readBmpFile(i43) == 0) {
                        break;
                    }
                    byte[] bArr10 = this.PicMemory;
                    b4 = b10;
                    i4 = (bArr10[c] & b11) + ((bArr10[19] & b11) << 8);
                    i5 = (bArr10[22] & b11) + ((bArr10[23] & b11) << 8);
                    byte b17 = bArr10[10];
                    i7 = b2;
                    for (i6 = i4 - 1; i6 >= 0; i6--) {
                        i24 = i5 - 1;
                        while (i24 >= 0) {
                            byte[] bArr11 = this.PicMemory;
                            boolean z4 = i43 == true ? 1 : 0;
                            int i45 = (i24 * i4 * 3) + (i6 * 3) + ((i4 % 4) * i24) + (bArr11[10] & b11);
                            byte[] bArr12 = this.imageMemory;
                            bArr12[i7] = bArr11[i45 + 2];
                            int i46 = i7 + 2;
                            bArr12[i7 + 1] = bArr11[i45 + 1];
                            i7 += 3;
                            bArr12[i46] = bArr11[i45];
                            i24--;
                            i43 = z4 ? 1 : 0;
                        }
                        boolean z5 = i43 == true ? 1 : 0;
                    }
                    boolean z6 = i43 == true ? 1 : 0;
                    i8 = b2;
                    i9 = i8;
                    i10 = -1;
                    while (i8 < i7) {
                        int i47 = i8;
                        byte[] bArr13 = this.imageMemory;
                        i22 = (bArr13[i47 == true ? 1 : 0] & b11) + ((bArr13[(i47 == true ? 1 : 0) + 1] & b11) << 8) + ((bArr13[(i47 == true ? 1 : 0) + 2] & b11) << 16);
                        if (i10 != i22) {
                            for (i23 = b2; i23 < i27; i23++) {
                                if (this.palitra[i23].color == i22) {
                                    if (i23 > 255) {
                                        break;
                                    }
                                    i9 = b4;
                                    break;
                                }
                            }
                            if (i9 != 0) {
                                break;
                                break;
                            }
                            i10 = i22;
                        }
                        i8 = (i47 == true ? 1 : 0) + 3;
                        b11 = UByte.MAX_VALUE;
                    }
                    i11 = b2;
                    iCalcCrc8 = 255;
                    while (i11 < i7) {
                        iCalcCrc8 = calcCrc8(this.imageMemory[i11] & 255, iCalcCrc8);
                        i11 = (i11 == true ? 1 : 0) + 1;
                    }
                    bArr = this.dataMemory;
                    i12 = i40 + 1;
                    bArr[i40] = b2;
                    if (i44 != 0) {
                        bArr[i12] = b2;
                        i12 = i40 + 2;
                    }
                    bArr[i12] = b2;
                    bArr[i12 + 1] = -51;
                    bArr[i12 + 2] = b4;
                    bArr[i12 + 3] = -70;
                    bArr[i12 + 4] = b4;
                    bArr[i12 + 5] = b2;
                    bArr[i12 + 6] = b4;
                    bArr[i12 + 7] = (byte) (i4 & 255);
                    bArr[i12 + 8] = b4;
                    bArr[i12 + 9] = (byte) ((i4 >> 8) & 255);
                    bArr[i12 + 10] = b4;
                    bArr[i12 + 11] = (byte) (i5 & 255);
                    bArr[i12 + 12] = b4;
                    bArr[i12 + 13] = (byte) ((i5 >> 8) & 255);
                    bArr[i12 + 14] = b4;
                    bArr[i12 + 15] = (byte) (i7 & 255);
                    bArr[i12 + 16] = b4;
                    bArr[i12 + 17] = (byte) ((i7 >> 8) & 255);
                    bArr[i12 + 18] = b4;
                    bArr[i12 + 19] = (byte) ((i7 >> 16) & 255);
                    bArr[i12 + 20] = b4;
                    bArr[i12 + 21] = (byte) (iCalcCrc8 & 255);
                    int i48 = i12 + 23;
                    bArr[i12 + 22] = b4;
                    if (i9 != 0) {
                        b5 = b3;
                    } else {
                        b5 = b4;
                    }
                    int i49 = i12 + 24;
                    bArr[i48] = b5;
                    i13 = i12 + 25;
                    bArr[i49] = b2;
                    byte[] bArr14 = this.imageMemory;
                    byte b18 = bArr14[b2];
                    b6 = UByte.MAX_VALUE;
                    i14 = (b18 & UByte.MAX_VALUE) + ((bArr14[b4] & UByte.MAX_VALUE) << 8) + ((bArr14[b3] & UByte.MAX_VALUE) << 16);
                    i15 = b;
                    i16 = b4;
                    while (i15 < i7) {
                        byte[] bArr15 = this.imageMemory;
                        int i50 = i15;
                        i18 = (bArr15[i15] & b6) + ((bArr15[i15 + 1] & b6) << 8) + ((bArr15[i50 + 2] & b6) << 16);
                        if (i14 != i18) {
                            if (i16 > 0) {
                                for (i21 = b2; i21 < i27; i21++) {
                                    if (this.palitra[i21].color == i14) {
                                        if (i9 != 0) {
                                            byte[] bArr16 = this.dataMemory;
                                            int i51 = i13 + 1;
                                            bArr16[i13] = (byte) i21;
                                            i13 += 2;
                                            bArr16[i51] = (byte) i16;
                                            break;
                                        }
                                        byte[] bArr17 = this.dataMemory;
                                        bArr17[i13] = (byte) (i21 & 255);
                                        int i52 = i13 + 2;
                                        bArr17[i13 + 1] = (byte) ((i21 >> 8) & 255);
                                        i13 += 3;
                                        bArr17[i52] = (byte) i16;
                                        break;
                                    }
                                }
                            }
                            i9 = i9 == true ? 1 : 0;
                            i14 = i18;
                            i16 = b4;
                        } else {
                            i19 = i16 + 1;
                            if (i19 >= 255) {
                                for (i20 = b2; i20 < i27; i20++) {
                                    if (this.palitra[i20].color == i18) {
                                        if (i9 != 0) {
                                            byte[] bArr18 = this.dataMemory;
                                            int i53 = i13 + 1;
                                            bArr18[i13] = (byte) i20;
                                            i13 += 2;
                                            bArr18[i53] = (byte) i19;
                                            break;
                                        }
                                        byte[] bArr19 = this.dataMemory;
                                        bArr19[i13] = (byte) (i20 & 255);
                                        int i54 = i13 + 2;
                                        bArr19[i13 + 1] = (byte) ((i20 >> 8) & 255);
                                        i13 += 3;
                                        bArr19[i54] = (byte) i19;
                                        break;
                                    }
                                    boolean z7 = i9 == true ? 1 : 0;
                                }
                                i16 = b2;
                            } else {
                                i9 = i9 == true ? 1 : 0;
                                i16 = i19;
                            }
                        }
                        i15 = i50 + 3;
                        i9 = i9;
                        b6 = UByte.MAX_VALUE;
                    }
                    z3 = i9 == true ? 1 : 0;
                    if (i16 > 0) {
                        for (i17 = b2; i17 < i27; i17++) {
                            if (this.palitra[i17].color == i14) {
                                if (z3) {
                                    byte[] bArr20 = this.dataMemory;
                                    int i55 = i13 + 1;
                                    bArr20[i13] = (byte) i17;
                                    i13 += 2;
                                    bArr20[i55] = (byte) i16;
                                    break;
                                    break;
                                }
                                byte[] bArr21 = this.dataMemory;
                                bArr21[i13] = (byte) (i17 & 255);
                                int i56 = i13 + 2;
                                bArr21[i13 + 1] = (byte) ((i17 >> 8) & 255);
                                i13 += 3;
                                bArr21[i56] = (byte) i16;
                                break;
                                break;
                            }
                        }
                    }
                    i40 = i13;
                    i43 = (z6 ? 1 : 0) + 1;
                    b10 = b4;
                    i44 = z3 ? 1 : 0;
                    b11 = UByte.MAX_VALUE;
                    c = 18;
                } else {
                    if (readBmp(getResources().openRawResource(this.IMAGES[i43])) == 0) {
                        break;
                    }
                    byte[] bArr110 = this.PicMemory;
                    b4 = b10;
                    i4 = (bArr110[c] & b11) + ((bArr110[19] & b11) << 8);
                    i5 = (bArr110[22] & b11) + ((bArr110[23] & b11) << 8);
                    byte b19 = bArr110[10];
                    i7 = b2;
                    while (i6 >= 0) {
                        i24 = i5 - 1;
                        while (i24 >= 0) {
                            byte[] bArr111 = this.PicMemory;
                            boolean z8 = i43 == true ? 1 : 0;
                            int i410 = (i24 * i4 * 3) + (i6 * 3) + ((i4 % 4) * i24) + (bArr111[10] & b11);
                            byte[] bArr112 = this.imageMemory;
                            bArr112[i7] = bArr111[i410 + 2];
                            int i411 = i7 + 2;
                            bArr112[i7 + 1] = bArr111[i410 + 1];
                            i7 += 3;
                            bArr112[i411] = bArr111[i410];
                            i24--;
                            i43 = z8 ? 1 : 0;
                        }
                        boolean z9 = i43 == true ? 1 : 0;
                    }
                    boolean z10 = i43 == true ? 1 : 0;
                    i8 = b2;
                    i9 = i8;
                    i10 = -1;
                    while (i8 < i7) {
                        int i412 = i8;
                        byte[] bArr113 = this.imageMemory;
                        i22 = (bArr113[i412 == true ? 1 : 0] & b11) + ((bArr113[(i412 == true ? 1 : 0) + 1] & b11) << 8) + ((bArr113[(i412 == true ? 1 : 0) + 2] & b11) << 16);
                        if (i10 != i22) {
                            while (i23 < i27) {
                                if (this.palitra[i23].color == i22) {
                                    if (i23 > 255) {
                                        break;
                                    }
                                    i9 = b4;
                                    break;
                                }
                            }
                            if (i9 != 0) {
                                break;
                            } else {
                                i10 = i22;
                            }
                        }
                        i8 = (i412 == true ? 1 : 0) + 3;
                        b11 = UByte.MAX_VALUE;
                    }
                    i11 = b2;
                    iCalcCrc8 = 255;
                    while (i11 < i7) {
                        iCalcCrc8 = calcCrc8(this.imageMemory[i11] & 255, iCalcCrc8);
                        i11 = (i11 == true ? 1 : 0) + 1;
                    }
                    bArr = this.dataMemory;
                    i12 = i40 + 1;
                    bArr[i40] = b2;
                    if (i44 != 0) {
                        bArr[i12] = b2;
                        i12 = i40 + 2;
                    }
                    bArr[i12] = b2;
                    bArr[i12 + 1] = -51;
                    bArr[i12 + 2] = b4;
                    bArr[i12 + 3] = -70;
                    bArr[i12 + 4] = b4;
                    bArr[i12 + 5] = b2;
                    bArr[i12 + 6] = b4;
                    bArr[i12 + 7] = (byte) (i4 & 255);
                    bArr[i12 + 8] = b4;
                    bArr[i12 + 9] = (byte) ((i4 >> 8) & 255);
                    bArr[i12 + 10] = b4;
                    bArr[i12 + 11] = (byte) (i5 & 255);
                    bArr[i12 + 12] = b4;
                    bArr[i12 + 13] = (byte) ((i5 >> 8) & 255);
                    bArr[i12 + 14] = b4;
                    bArr[i12 + 15] = (byte) (i7 & 255);
                    bArr[i12 + 16] = b4;
                    bArr[i12 + 17] = (byte) ((i7 >> 8) & 255);
                    bArr[i12 + 18] = b4;
                    bArr[i12 + 19] = (byte) ((i7 >> 16) & 255);
                    bArr[i12 + 20] = b4;
                    bArr[i12 + 21] = (byte) (iCalcCrc8 & 255);
                    int i413 = i12 + 23;
                    bArr[i12 + 22] = b4;
                    if (i9 != 0) {
                        b5 = b3;
                    } else {
                        b5 = b4;
                    }
                    int i414 = i12 + 24;
                    bArr[i413] = b5;
                    i13 = i12 + 25;
                    bArr[i414] = b2;
                    byte[] bArr114 = this.imageMemory;
                    byte b110 = bArr114[b2];
                    b6 = UByte.MAX_VALUE;
                    i14 = (b110 & UByte.MAX_VALUE) + ((bArr114[b4] & UByte.MAX_VALUE) << 8) + ((bArr114[b3] & UByte.MAX_VALUE) << 16);
                    i15 = b;
                    i16 = b4;
                    while (i15 < i7) {
                        byte[] bArr115 = this.imageMemory;
                        int i57 = i15;
                        i18 = (bArr115[i15] & b6) + ((bArr115[i15 + 1] & b6) << 8) + ((bArr115[i57 + 2] & b6) << 16);
                        if (i14 != i18) {
                            if (i16 > 0) {
                                while (i21 < i27) {
                                    if (this.palitra[i21].color == i14) {
                                        if (i9 != 0) {
                                            byte[] bArr116 = this.dataMemory;
                                            int i58 = i13 + 1;
                                            bArr116[i13] = (byte) i21;
                                            i13 += 2;
                                            bArr116[i58] = (byte) i16;
                                            break;
                                        }
                                        byte[] bArr117 = this.dataMemory;
                                        bArr117[i13] = (byte) (i21 & 255);
                                        int i59 = i13 + 2;
                                        bArr117[i13 + 1] = (byte) ((i21 >> 8) & 255);
                                        i13 += 3;
                                        bArr117[i59] = (byte) i16;
                                        break;
                                    }
                                }
                            }
                            i9 = i9 == true ? 1 : 0;
                            i14 = i18;
                            i16 = b4;
                        } else {
                            i19 = i16 + 1;
                            if (i19 >= 255) {
                                while (i20 < i27) {
                                    if (this.palitra[i20].color == i18) {
                                        if (i9 != 0) {
                                            byte[] bArr118 = this.dataMemory;
                                            int i510 = i13 + 1;
                                            bArr118[i13] = (byte) i20;
                                            i13 += 2;
                                            bArr118[i510] = (byte) i19;
                                            break;
                                        }
                                        byte[] bArr119 = this.dataMemory;
                                        bArr119[i13] = (byte) (i20 & 255);
                                        int i511 = i13 + 2;
                                        bArr119[i13 + 1] = (byte) ((i20 >> 8) & 255);
                                        i13 += 3;
                                        bArr119[i511] = (byte) i19;
                                        break;
                                    }
                                    boolean z11 = i9 == true ? 1 : 0;
                                }
                                i16 = b2;
                            } else {
                                i9 = i9 == true ? 1 : 0;
                                i16 = i19;
                            }
                        }
                        i15 = i57 + 3;
                        i9 = i9;
                        b6 = UByte.MAX_VALUE;
                    }
                    z3 = i9 == true ? 1 : 0;
                    if (i16 > 0) {
                        while (i17 < i27) {
                            if (this.palitra[i17].color == i14) {
                                if (z3) {
                                    byte[] bArr22 = this.dataMemory;
                                    int i512 = i13 + 1;
                                    bArr22[i13] = (byte) i17;
                                    i13 += 2;
                                    bArr22[i512] = (byte) i16;
                                    break;
                                }
                                byte[] bArr23 = this.dataMemory;
                                bArr23[i13] = (byte) (i17 & 255);
                                int i513 = i13 + 2;
                                bArr23[i13 + 1] = (byte) ((i17 >> 8) & 255);
                                i13 += 3;
                                bArr23[i513] = (byte) i16;
                                break;
                            }
                        }
                    }
                    i40 = i13;
                    i43 = (z10 ? 1 : 0) + 1;
                    b10 = b4;
                    i44 = z3 ? 1 : 0;
                    b11 = UByte.MAX_VALUE;
                    c = 18;
                }
            }
            byte b20 = b10;
            final float f = i40;
            final float f2 = i26;
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda51
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1037x897e58c5(f2, f);
                }
            });
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda52
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1038xb2d2ae06();
                }
            });
            bArr2[b2] = -57;
            bArr2[b20] = (byte) (i40 & 255);
            bArr2[b3] = (byte) ((i40 >> 8) & 255);
            bArr2[b] = (byte) ((i40 >> 16) & 255);
            bArr2[c2] = (byte) (i27 & 255);
            bArr2[5] = (byte) ((i27 >> 8) & 255);
            bArr2[6] = (byte) ((i27 >> 16) & 255);
            bArr2[7] = (byte) (i26 & 255);
            bArr2[i2] = (byte) ((i26 >> 8) & 255);
            bArr2[9] = (byte) ((i26 >> 16) & 255);
            for (int i60 = b2; i60 < 9; i60++) {
                bArr2[i60 + 10] = b2;
            }
            int i61 = b2;
            int iCalcCrc9 = 255;
            while (i61 < 18) {
                i61++;
                iCalcCrc9 = calcCrc8(bArr2[i61] & 255, iCalcCrc9);
            }
            bArr2[19] = (byte) (iCalcCrc9 & 255);
            Terminal.sendArray(bArr2, TAG);
            while (System.currentTimeMillis() - System.currentTimeMillis() < j) {
            }
            this.lastPacket = -1;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            while (System.currentTimeMillis() - jCurrentTimeMillis2 < 30000 && this.lastPacket != 200) {
            }
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda53
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1039xdc270347();
                }
            });
            int i62 = b2;
            int iCalcCrc10 = 255;
            while (i62 < 18) {
                i62++;
                iCalcCrc10 = calcCrc8(bArr2[i62] & 255, iCalcCrc10);
            }
            this.needAddress = b2 == true ? 1 : 0;
            int i63 = i * 2;
            while (this.needAddress >= 0) {
                int i64 = 0;
                while (true) {
                    int i65 = 15;
                    if (i64 < 15) {
                        int i66 = i2;
                        int i67 = 0;
                        while (i67 < i66) {
                            if (((this.bitmap[i64] >> i67) & 1) == 0) {
                                int i68 = this.needAddress + (((i64 * 8) + i67) * i65);
                                bArr2[0] = -59;
                                bArr2[b20] = (byte) (i68 & 255);
                                bArr2[b3] = (byte) ((i68 >> 8) & 255);
                                bArr2[b] = (byte) ((i68 >> 16) & 255);
                                for (int i69 = 0; i69 < i65; i69++) {
                                    int i70 = i68 + i69;
                                    if (i70 >= i40) {
                                        bArr2[i69 + 4] = -1;
                                    } else {
                                        bArr2[i69 + 4] = this.dataMemory[i70];
                                    }
                                }
                                int i71 = 0;
                                int iCalcCrc11 = 255;
                                while (i71 < 18) {
                                    i71++;
                                    iCalcCrc11 = calcCrc8(bArr2[i71] & 255, iCalcCrc11);
                                }
                                bArr2[19] = (byte) (iCalcCrc11 & 255);
                                int i72 = i68 + 15;
                                Terminal.sendArray(bArr2, TAG);
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                while (true) {
                                    long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
                                    i3 = i40;
                                    if (jCurrentTimeMillis4 >= i && jCurrentTimeMillis4 >= i63) {
                                        break;
                                    } else {
                                        i40 = i3 == true ? 1 : 0;
                                    }
                                }
                                if (i3 > 0) {
                                    this.updateProgress = (i72 * 100) / (i3 == true ? 1 : 0);
                                }
                            } else {
                                i3 = i40 == true ? 1 : 0;
                            }
                            i67++;
                            i40 = i3;
                            i65 = 15;
                        }
                        boolean z12 = i40 == true ? 1 : 0;
                        i64++;
                        i2 = i66;
                    }
                }
            }
            bArr2[0] = b;
            bArr2[b20] = -86;
            bArr2[b3] = 0;
            bArr2[b] = 0;
            bArr2[c2] = 0;
            Terminal.sendArray(bArr2, TAG);
            z2 = b20;
        } else {
            z2 = 1;
        }
        enableMainButtons(z2);
    }

    /* JADX INFO: renamed from: lambda$downloadImagesWithCompression$12$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1032xbad8ae80() {
        this.text_updateInfo2.setText("enter to bootloader");
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesWithCompression$13$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1033xe42d03c1() {
        this.text_updateInfo3.setText("version bootloader: " + this.versionBootloader);
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesWithCompression$14$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1034xd815902() {
        this.text_updateInfo2.setText("compression, create palitra data");
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesWithCompression$15$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1035x36d5ae43() {
        this.text_updateInfo2.setText("compression, bubble sorter");
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesWithCompression$16$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1036x602a0384() {
        this.text_updateInfo2.setText("compression, zip images");
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesWithCompression$17$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1037x897e58c5(float f, float f2) {
        this.text_updateInfo2.setText("compression:" + (f / f2) + ", length:" + f2);
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesWithCompression$18$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1038xb2d2ae06() {
        this.text_updateInfo2.setText("clear memory");
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadImagesWithCompression$19$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1039xdc270347() {
        this.text_updateInfo2.setText("upload images with compression");
        this.updateProgress = 0;
    }

    public void setBroadcast() {
        this.br = new BroadcastReceiver() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment.3
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    int[] intArray = extras.getIntArray(Intents.INTENT_RX_UPDATE_ARRAY);
                    if (intArray != null) {
                        if (intArray[0] == 165) {
                            CheckUpdateFragment.this.isPacketOk = true;
                            CheckUpdateFragment.this.sendByte(intArray[1] + (intArray[2] << 8) + (intArray[3] << 16), intArray[4] + (intArray[5] << 8));
                        }
                        if (intArray[0] == 168) {
                            CheckUpdateFragment.this.isPacketOk = true;
                            CheckUpdateFragment.this.viewUpdateInfo(intArray);
                        }
                        if (intArray[0] == 200) {
                            CheckUpdateFragment.this.isPacketOk = true;
                            CheckUpdateFragment.this.lastPacket = ItemTouchHelper.Callback.DEFAULT_DRAG_ANIMATION_DURATION;
                            CheckUpdateFragment.this.needAddress = intArray[1] + (intArray[2] << 8) + (intArray[3] << 16);
                            if (CheckUpdateFragment.this.needAddress == 16777215) {
                                CheckUpdateFragment.this.needAddress = -1;
                            }
                            for (int i = 0; i < 15; i++) {
                                CheckUpdateFragment.this.bitmap[i] = intArray[i + 4];
                            }
                        }
                    }
                    if (extras.getBoolean(Intents.INTENT_RX_UPDATE_CONNECTED)) {
                        TextView textView = CheckUpdateFragment.this.text_updateInfo3;
                    } else {
                        TextView textView2 = CheckUpdateFragment.this.text_updateInfo3;
                    }
                    JSONObject jSONObject = null;
                    String string = extras.getString("firmware_json", null);
                    if (string != null) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(string);
                            try {
                                Log.i(CheckUpdateFragment.TAG, "firmware_json, jArray: " + jSONObject2.toString());
                                String string2 = jSONObject2.getString("name");
                                String string3 = jSONObject2.getString("addr");
                                String string4 = jSONObject2.getString("len");
                                String string5 = jSONObject2.getString("data");
                                if (string2.equals(CheckUpdateFragment.this.serverName)) {
                                    CheckUpdateFragment.this.serverLine = Integer.parseInt(string3);
                                    CheckUpdateFragment.this.serverQuantity = Integer.parseInt(string4);
                                    CheckUpdateFragment.this.serverData = string5;
                                    CheckUpdateFragment.this.serverResult = 1;
                                } else {
                                    CheckUpdateFragment.this.serverResult = 0;
                                }
                            } catch (Exception e) {
                                e = e;
                                jSONObject = jSONObject2;
                                e.printStackTrace();
                                if (jSONObject == null) {
                                    Log.i(CheckUpdateFragment.TAG, "firmware_json, формат JSON не соответствует");
                                } else {
                                    Log.e(CheckUpdateFragment.TAG, "firmware_json, exception: " + jSONObject);
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                    CheckUpdateFragment.this.versionModem = extras.getString(Intents.INTENT_VERSION_MODEM);
                }
            }
        };
        IntentFilter intentFilter = new IntentFilter(BROADCAST_ACTION);
        if (Build.VERSION.SDK_INT >= 34) {
            this.activity.registerReceiver(this.br, intentFilter, 2);
        } else {
            this.activity.registerReceiver(this.br, intentFilter);
        }
    }

    public void downloadFirmware(final int i, final boolean z, int i2) {
        if (this.text_updateInfo2 == null || this.seek_updateInfo == null) {
            return;
        }
        new Thread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m995x9b139585(i, z);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$downloadFirmware$25$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m995x9b139585(int i, boolean z) {
        byte[] bArr = new byte[20];
        enableMainButtons(false);
        this.isPacketOk = false;
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (System.currentTimeMillis() - jCurrentTimeMillis < 3000 && !this.isPacketOk) {
        }
        if (!this.isPacketOk) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda24
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m991xf5c24081();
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
                this.activity.sendBroadcast(intent);
                while (System.currentTimeMillis() - System.currentTimeMillis() < 2000) {
                }
                this.activity.sendBroadcast(intent);
                while (System.currentTimeMillis() - System.currentTimeMillis() < 3000) {
                }
                this.activity.sendBroadcast(intent);
                this.isPacketOk = false;
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda25
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m992x1f1695c2();
                    }
                });
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                while (System.currentTimeMillis() - jCurrentTimeMillis2 < 30000 && !this.isPacketOk && isAction) {
                }
            }
            if (this.isPacketOk) {
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda26
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m993x486aeb03();
                    }
                });
                int i3 = this.versionBootloaderB;
                int i4 = this.versionBootloaderA;
                if ((i4 == 13 || i4 == 14 || i4 == 15) && i3 >= 3) {
                    downloadFirmwareCompression(i, z, 1);
                } else if (i4 == 1 && i3 == 2) {
                    downloadFirmwareCompression(i, z, 4);
                } else if (i4 == 13 || i4 == 14 || i4 == 15) {
                    downloadFirmwareSimple(i, z, 1);
                } else {
                    downloadFirmwareSimple(i, z, 7);
                }
            }
            if (!this.isPacketOk) {
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda27
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m994x71bf4044();
                    }
                });
            }
        }
        Log.i(TAG, "download close");
        Intent intent2 = new Intent(Intents.MAIN_BROADCAST_ACTION);
        intent2.putExtra(Intents.INTENT_START_CONNECTED, true);
        this.activity.sendBroadcast(intent2);
        enableMainButtons(true);
    }

    /* JADX INFO: renamed from: lambda$downloadFirmware$21$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m991xf5c24081() {
        this.text_updateInfo2.setText(getString(R.string.update_enter_to_bootloader));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmware$22$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m992x1f1695c2() {
        this.text_updateInfo2.setText(getString(R.string.update_waiting_bootloader));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmware$23$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m993x486aeb03() {
        this.text_updateInfo3.setText(this.versionBootloader);
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmware$24$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m994x71bf4044() {
        this.text_updateInfo2.setText(getString(R.string.update_no_connection));
        this.updateProgress = 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void downloadFirmwareSimple(int i, boolean z, int i2) {
        long j;
        char c;
        int i3;
        byte b;
        byte b2;
        long j2;
        int i4;
        int i5;
        boolean z2;
        int i6;
        byte b3;
        int i7;
        int i8;
        int i9;
        int i10;
        byte[] bArr = new byte[20];
        char c2 = 1;
        if (i != 0) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m1010x2c551d34();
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
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m1011x55a97275();
                    }
                });
                return;
            }
            int i11 = this.versionBootloaderB;
            int i12 = this.versionBootloaderA;
            int i13 = 16;
            int i14 = 2;
            int i15 = -1;
            byte b4 = 3;
            byte b5 = 0;
            if (i12 != 1 || i11 != 0) {
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda9
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m1012x7efdc7b6();
                    }
                });
                byte b6 = (i12 == 1 && i11 == 1) ? (byte) 10 : (byte) -89;
                bArr[0] = b6;
                int i16 = this.endAddr;
                int i17 = this.startAddr;
                bArr[1] = (byte) ((i16 - i17) & 255);
                bArr[2] = (byte) (((i16 - i17) >> 8) & 255);
                bArr[3] = (byte) (((i16 - i17) >> 16) & 255);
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
                this.activity.sendBroadcast(intent);
                while (System.currentTimeMillis() - System.currentTimeMillis() < j) {
                }
                this.activity.sendBroadcast(intent);
                while (System.currentTimeMillis() - System.currentTimeMillis() < 3000) {
                }
                this.activity.sendBroadcast(intent);
                this.isPacketOk = false;
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda11
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m1013xa8521cf7();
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
                int i18 = this.typeFirmwareDevice;
                if (i18 < 0) {
                    this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda12
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m1014x3591708d();
                        }
                    });
                } else {
                    if (i18 == 0 && z) {
                        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda13
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m1015x5ee5c5ce();
                            }
                        });
                    } else {
                        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda14
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m1016x883a1b0f();
                            }
                        });
                    }
                    this.needAddress = -1;
                    Log.i(TAG, "version Bootloader: " + this.versionBootloader);
                    int i19 = 50;
                    if (this.versionBootloader.equals("1.0") || this.versionBootloader.equals("1.1")) {
                        c = 1;
                        i3 = 2;
                        b = 3;
                        b2 = 0;
                        j2 = DragonflyTimersSender.SEND_DELAY_MS;
                        int i20 = i2 * 4;
                        int i21 = 0;
                        int i22 = 0;
                        boolean z3 = false;
                        int i23 = 0;
                        int i24 = i2;
                        while (i21 < this.endAddr - this.startAddr) {
                            bArr[0] = ByteCompanionObject.MIN_VALUE;
                            bArr[1] = (byte) (i21 & 255);
                            bArr[2] = (byte) ((i21 >> 8) & 255);
                            bArr[3] = (byte) ((i21 >> 16) & 255);
                            int i25 = 0;
                            int i26 = 0;
                            while (i25 < i13) {
                                byte b7 = this.PicMemory[this.startAddr + i21 + i25];
                                bArr[i25 + 4] = b7;
                                i26 += b7;
                                i25++;
                                i13 = 16;
                            }
                            bArr[0] = (byte) (bArr[0] | ((byte) (i26 & 127)));
                            int i27 = i22 + 1;
                            if (i27 >= this.listFirmwares.get(this.positionListFirmwares).counter) {
                                i21 += 16;
                                i27 = 0;
                            }
                            Terminal.sendArray(bArr, TAG);
                            long jCurrentTimeMillis6 = System.currentTimeMillis();
                            while (true) {
                                long jCurrentTimeMillis7 = System.currentTimeMillis() - jCurrentTimeMillis6;
                                i4 = i27;
                                if (jCurrentTimeMillis7 >= i24 && (jCurrentTimeMillis7 >= i20 || Terminal.service == null || Terminal.service.socket == null || !Terminal.service.socket.writePending)) {
                                    break;
                                } else {
                                    i27 = i4;
                                }
                            }
                            if (z3 && i21 - this.needAddress < 1024) {
                                this.needAddress = -1;
                            }
                            this.updateProgress = (i21 * 100) / (this.endAddr - this.startAddr);
                            if (this.needAddress != -1) {
                                if (z3) {
                                    Log.i(TAG, "change address from: " + i21 + " to: " + this.needAddress + ", connect is bad");
                                } else {
                                    Log.i(TAG, "change address from: " + i21 + " to: " + this.needAddress);
                                }
                                i21 = this.needAddress;
                                this.needAddress = -1;
                                int i28 = i23 + 1;
                                if (i28 > 50) {
                                    i24 = 50;
                                    i20 = 50;
                                    i5 = i28;
                                    i6 = 0;
                                    z2 = true;
                                } else {
                                    i5 = i28;
                                    z2 = z3;
                                    i6 = 0;
                                }
                            } else {
                                i5 = i23;
                                z2 = z3;
                                i6 = i4;
                            }
                            if (!isAction) {
                                break;
                            }
                            i22 = i6;
                            z3 = z2;
                            i23 = i5;
                            i13 = 16;
                        }
                    } else {
                        int i29 = i2 * 2;
                        int i30 = i2;
                        int i31 = i29;
                        int i32 = 0;
                        int i33 = 0;
                        int i34 = 0;
                        char c3 = 0;
                        int i35 = 0;
                        while (true) {
                            if (i32 >= i19) {
                                c = c2;
                                i3 = i14;
                                b = b4;
                                b2 = b5;
                                j2 = DragonflyTimersSender.SEND_DELAY_MS;
                                break;
                            }
                            int i36 = i15;
                            b = b4;
                            int i37 = i30;
                            int i38 = i31;
                            j2 = DragonflyTimersSender.SEND_DELAY_MS;
                            while (true) {
                                b2 = b5;
                                if (i33 >= this.endAddr - this.startAddr) {
                                    c = c2;
                                    i3 = i14;
                                    i7 = i36;
                                    break;
                                }
                                bArr[b2] = -91;
                                bArr[c2] = (byte) (i33 & 255);
                                bArr[i14] = (byte) ((i33 >> 8) & 255);
                                bArr[b] = (byte) ((i33 >> 16) & 255);
                                c = c2;
                                int i39 = b2;
                                int i40 = i39;
                                while (i39 < 15) {
                                    int i41 = i14;
                                    byte b8 = this.PicMemory[this.startAddr + i33 + i39];
                                    bArr[i39 + 4] = b8;
                                    i40 += b8;
                                    i39++;
                                    i14 = i41;
                                }
                                i3 = i14;
                                bArr[19] = (byte) (i40 & 255);
                                int i42 = i34 + 1;
                                if (i42 >= this.listFirmwares.get(this.positionListFirmwares).counter) {
                                    i9 = i33 + 15;
                                    i7 = i9;
                                    i8 = b2;
                                } else {
                                    i8 = i42;
                                    i9 = i33;
                                    i7 = i36;
                                }
                                Terminal.sendArray(bArr, TAG);
                                long jCurrentTimeMillis8 = System.currentTimeMillis();
                                while (true) {
                                    long jCurrentTimeMillis9 = System.currentTimeMillis() - jCurrentTimeMillis8;
                                    i10 = i8;
                                    if (jCurrentTimeMillis9 >= i37 && (jCurrentTimeMillis9 >= i38 || !Terminal.service.socket.writePending)) {
                                        break;
                                    } else {
                                        i8 = i10;
                                    }
                                }
                                if (c3 != 0 && i9 - this.needAddress < 1024) {
                                    this.needAddress = -1;
                                }
                                this.updateProgress = (i9 * 100) / (this.endAddr - this.startAddr);
                                if (this.needAddress != -1) {
                                    if (c3 != 0) {
                                        Log.i(TAG, "change address from: " + i9 + " to: " + this.needAddress + ", connect is bad");
                                    } else {
                                        Log.i(TAG, "change address from: " + i9 + " to: " + this.needAddress);
                                    }
                                    int i43 = this.needAddress;
                                    this.needAddress = -1;
                                    int i44 = i35 + 1;
                                    if (i44 > 500) {
                                        i33 = i43;
                                        i38 = i2 * 3;
                                        i35 = i44;
                                        i34 = b2;
                                        c3 = c;
                                        i37 = i29;
                                    } else {
                                        i33 = i43;
                                        i35 = i44;
                                        i34 = b2;
                                    }
                                } else {
                                    i33 = i9;
                                    i34 = i10;
                                }
                                if (!isAction) {
                                    break;
                                }
                                i36 = i7;
                                b5 = b2;
                                c2 = c;
                                i14 = i3;
                            }
                            this.needAddress = -2;
                            long jCurrentTimeMillis10 = System.currentTimeMillis();
                            while (System.currentTimeMillis() - jCurrentTimeMillis10 < DragonflyTimersSender.SEND_DELAY_MS && this.needAddress == -2 && isAction) {
                            }
                            Log.i(TAG, "checkEnd, needAddress:" + this.needAddress + ", last:" + i7);
                            StringBuilder sb = new StringBuilder("checkEnd, length:");
                            sb.append(this.endAddr - this.startAddr);
                            Log.i(TAG, sb.toString());
                            int i45 = this.needAddress;
                            if (i45 == -1) {
                                break;
                            }
                            if (i33 >= 0) {
                                i33 = i45;
                            }
                            i32++;
                            b4 = b;
                            i30 = i37;
                            i31 = i38;
                            b5 = b2;
                            c2 = c;
                            i14 = i3;
                            i15 = -1;
                            i19 = 50;
                        }
                    }
                    boolean z4 = isAction;
                    if (z4 && !(this.typeFirmwareDevice == 0 && z)) {
                        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda15
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m1017xb18e7050();
                            }
                        });
                        int i46 = this.typeDevice;
                        int i47 = i3;
                        if (i46 == i47 || i46 == 4) {
                            bArr[b2] = b;
                            bArr[c] = -86;
                            bArr[2] = b2;
                            bArr[b] = b2;
                            bArr[4] = b2;
                            for (int i48 = b2; i48 < 5; i48++) {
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
                                    this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda16
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.m1018xdae2c591();
                                        }
                                    });
                                } else {
                                    this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda17
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.m1019x4371ad2();
                                        }
                                    });
                                }
                            }
                        } else {
                            bArr[b2] = b;
                            bArr[c] = -86;
                            bArr[i47] = b2;
                            bArr[b] = b2;
                            bArr[4] = b2;
                            for (int i49 = b2; i49 < 5; i49++) {
                                Terminal.sendArray(bArr, TAG);
                                while (System.currentTimeMillis() - System.currentTimeMillis() < 50) {
                                }
                            }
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
                                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda4
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m1020x2d8b7013();
                                    }
                                });
                            } else {
                                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda5
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m1021x56dfc554();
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
                                        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda6
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                this.f$0.m1022x80341a95();
                                            }
                                        });
                                        b3 = 0;
                                        bArr[0] = b;
                                    } else {
                                        b3 = 0;
                                        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda7
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                this.f$0.m1023xa9886fd6();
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
                }
            }
        }
        Log.i(TAG, "download close");
        enableMainButtons(true);
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$26$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1010x2c551d34() {
        this.text_updateInfo2.setText(getString(R.string.update_open_bin));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$27$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1011x55a97275() {
        this.text_updateInfo2.setText(getString(R.string.update_not_open_bin));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$28$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1012x7efdc7b6() {
        this.text_updateInfo2.setText(getString(R.string.update_clear_memory));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$29$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1013xa8521cf7() {
        this.text_updateInfo2.setText(getString(R.string.update_waiting_bootloader));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$30$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1014x3591708d() {
        this.text_updateInfo2.setText(getString(R.string.update_no_access));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$31$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1015x5ee5c5ce() {
        this.text_updateInfo2.setText(getString(R.string.update_download_firmware) + this.version[0] + "." + this.version[1] + "." + this.version[2] + "." + this.version[3]);
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$32$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1016x883a1b0f() {
        this.text_updateInfo2.setText(getString(R.string.update_storage_firmware) + this.version[0] + "." + this.version[1] + "." + this.version[2] + "." + this.version[3]);
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$33$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1017xb18e7050() {
        this.text_updateInfo2.setText(getString(R.string.update_is_stored));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$34$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1018xdae2c591() {
        this.text_updateInfo2.setText(getString(R.string.update_upgraded));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$35$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1019x4371ad2() {
        this.text_updateInfo2.setText(getString(R.string.update_bad_crc));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$36$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1020x2d8b7013() {
        this.text_updateInfo2.setText(getString(R.string.update_error_download));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$37$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1021x56dfc554() {
        this.text_updateInfo2.setText(getString(R.string.update_write_to_memory));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$38$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1022x80341a95() {
        this.text_updateInfo2.setText(getString(R.string.update_upgraded));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareSimple$39$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1023xa9886fd6() {
        this.text_updateInfo2.setText(getString(R.string.update_bad_crc));
    }

    public void downloadFirmwareCompression(int i, boolean z, int i2) {
        int i3;
        int i4;
        byte[] bArr = new byte[20];
        if (i != 0) {
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda28
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m996xfe7371b8();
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
                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda33
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m997x27c7c6f9();
                    }
                });
                return;
            }
            this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda34
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m998x511c1c3a();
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
                    this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda35
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.m999x7a70717b();
                        }
                    });
                } else {
                    if (i10 == 0 && z) {
                        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda36
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m1000xa3c4c6bc();
                            }
                        });
                    } else {
                        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda37
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m1001xcd191bfd();
                            }
                        });
                    }
                    this.needAddress = 0;
                    Log.i(TAG, "version Bootloader: " + this.versionBootloader);
                    int i11 = i2 * 2;
                    int i12 = this.endAddr - this.startAddr;
                    while (this.needAddress >= 0) {
                        byte b4 = b3;
                        int i13 = i5;
                        int i14 = i13;
                        while (true) {
                            int i15 = 15;
                            if (i13 >= 15) {
                                break;
                            }
                            byte b5 = b2;
                            int i16 = i5;
                            while (i16 < i9) {
                                if (((this.bitmap[i13] >> i16) & 1) == 0) {
                                    int i17 = this.needAddress + (((i13 * 8) + i16) * 15);
                                    bArr[i5] = -43;
                                    bArr[1] = (byte) (i17 & 255);
                                    bArr[2] = (byte) ((i17 >> 8) & i8);
                                    bArr[b5] = (byte) ((i17 >> 16) & i8);
                                    int i18 = i5;
                                    while (i18 < i15) {
                                        if (i17 + i18 >= i12) {
                                            bArr[i18 + 4] = b4;
                                        } else {
                                            bArr[i18 + 4] = this.PicMemory[this.startAddr + i17 + i18];
                                        }
                                        i18++;
                                        i5 = i5;
                                        i15 = 15;
                                    }
                                    i3 = i5;
                                    int iCalcCrc8 = i8;
                                    int i19 = i3;
                                    while (i19 < 18) {
                                        i19++;
                                        iCalcCrc8 = calcCrc8(bArr[i19] & i8, iCalcCrc8);
                                    }
                                    bArr[19] = (byte) (iCalcCrc8 & 255);
                                    int i20 = i17 + 15;
                                    Terminal.sendArray(bArr, TAG);
                                    long jCurrentTimeMillis5 = System.currentTimeMillis();
                                    while (true) {
                                        long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis5;
                                        i4 = i20;
                                        if (jCurrentTimeMillis6 >= i2 && jCurrentTimeMillis6 >= i11) {
                                            break;
                                        } else {
                                            i20 = i4;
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
                            b2 = b5;
                            i8 = 255;
                            i9 = 8;
                        }
                        int i21 = i5;
                        byte b6 = b2;
                        if (i14 == 0) {
                            Terminal.sendArray(bArr, TAG);
                            while (System.currentTimeMillis() - System.currentTimeMillis() < 50) {
                            }
                        }
                        b3 = b4;
                        b2 = b6;
                        i5 = i21;
                        i8 = 255;
                        i9 = 8;
                    }
                    byte b7 = i5;
                    byte b8 = b2;
                    boolean z2 = isAction;
                    if (z2 && !(this.typeFirmwareDevice == 0 && z)) {
                        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda38
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f$0.m1002xf66d713e();
                            }
                        });
                        int i22 = this.typeDevice;
                        if (i22 == 2 || i22 == 4) {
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
                            this.isCrcOk = true;
                            this.isPacketOk = b7;
                            long jCurrentTimeMillis7 = System.currentTimeMillis();
                            while (System.currentTimeMillis() - jCurrentTimeMillis7 < DragonflyTimersSender.SEND_DELAY_MS && (System.currentTimeMillis() - jCurrentTimeMillis7 <= 2000 || (!this.isPacketOk && isAction))) {
                            }
                            if (this.isPacketOk && isAction) {
                                if (this.isCrcOk) {
                                    this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda39
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.m1003x1fc1c67f();
                                        }
                                    });
                                } else {
                                    this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda40
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            this.f$0.m1004x49161bc0();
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
                            for (int i24 = b7; i24 < 5; i24++) {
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
                        Log.i(TAG, "Tester6, isPacketOk:" + this.isPacketOk + ", isAction:" + isAction + ", isDownloadFalse:" + this.isDownloadFalse);
                        if (this.isPacketOk && isAction) {
                            if (this.isDownloadFalse) {
                                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda41
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m1005x726a7101();
                                    }
                                });
                            } else {
                                this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda29
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f$0.m1006xffa9c497();
                                    }
                                });
                                bArr[0] = -90;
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
                                Log.i(TAG, "UpdateInfo, isPacketOk:" + this.isPacketOk + ", isCrcOk:" + this.isCrcOk);
                                if (this.isPacketOk && isAction) {
                                    if (this.isCrcOk) {
                                        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda30
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                this.f$0.m1007x28fe19d8();
                                            }
                                        });
                                    } else {
                                        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda31
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                this.f$0.m1008x52526f19();
                                            }
                                        });
                                    }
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
        Log.i(TAG, "download close");
        enableMainButtons(true);
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$40$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m996xfe7371b8() {
        this.text_updateInfo2.setText(getString(R.string.update_open_bin));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$41$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m997x27c7c6f9() {
        this.text_updateInfo2.setText(getString(R.string.update_not_open_bin));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$42$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m998x511c1c3a() {
        this.text_updateInfo2.setText(getString(R.string.update_clear_memory));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$43$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m999x7a70717b() {
        this.text_updateInfo2.setText(getString(R.string.update_no_access));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$44$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1000xa3c4c6bc() {
        this.text_updateInfo2.setText(getString(R.string.update_download_firmware) + this.version[0] + "." + this.version[1] + "." + this.version[2] + "." + this.version[3]);
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$45$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1001xcd191bfd() {
        this.text_updateInfo2.setText(getString(R.string.update_storage_firmware) + this.version[0] + "." + this.version[1] + "." + this.version[2] + "." + this.version[3]);
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$46$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1002xf66d713e() {
        this.text_updateInfo2.setText(getString(R.string.update_is_stored));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$47$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1003x1fc1c67f() {
        this.text_updateInfo2.setText(getString(R.string.update_upgraded));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$48$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1004x49161bc0() {
        this.text_updateInfo2.setText(getString(R.string.update_bad_crc));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$49$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1005x726a7101() {
        this.text_updateInfo2.setText(getString(R.string.update_error_download));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$50$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1006xffa9c497() {
        this.text_updateInfo2.setText(getString(R.string.update_write_to_memory));
        this.updateProgress = 0;
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$51$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1007x28fe19d8() {
        this.text_updateInfo2.setText(getString(R.string.update_upgraded));
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareCompression$52$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1008x52526f19() {
        this.text_updateInfo2.setText(getString(R.string.update_bad_crc));
    }

    public void downloadFirmwareOnServer(final String str) {
        new Thread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1009x604c6bbe(str);
            }
        }).start();
    }

    /* JADX INFO: renamed from: lambda$downloadFirmwareOnServer$53$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1009x604c6bbe(String str) {
        int i;
        this.serverName = str;
        int i2 = 0;
        String str2 = "";
        int i3 = 0;
        while (i2 < 100000) {
            this.serverResult = -1;
            Intent intent = new Intent(Intents.MAIN_BROADCAST_ACTION);
            intent.putExtra("get_firmware", true);
            intent.putExtra("firmware_name", str);
            intent.putExtra("firmware_line", i2);
            intent.putExtra("firmware_quantity", 300);
            this.activity.sendBroadcast(intent);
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
        StringBuilder sb = new StringBuilder("lastPacket: ");
        sb.append(Integer.toHexString(this.lastPacket));
        Log.i(TAG, sb.toString());
    }

    public void setUpdate(int[] iArr) {
        this.activity.getPreferences(0).edit().apply();
    }

    public void onClickUpdate() {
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
            Toast.makeText(this.activity, getString(R.string.update_select_version), 0).show();
        }
    }

    public void onClickTest(View view) {
        downloadFirmwareOnServer("12.0.2.2");
    }

    public void viewListPanel() {
        ListView listView = (ListView) this.rootView.findViewById(R.id.list_panel);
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
            this.adapterListPanel = new SimpleAdapter(this.activity, this.arrayListPanel, R.layout.list_update, new String[]{TIME, TITLE, DESCRIPTION, ICON}, new int[]{R.id.text_time, R.id.text1, R.id.text2, R.id.img});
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

        /* synthetic */ DrawerItemClickListener(CheckUpdateFragment checkUpdateFragment, AnonymousClass1 anonymousClass1) {
            this();
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            String string = adapterView.getTag() != null ? adapterView.getTag().toString() : "";
            Log.i(CheckUpdateFragment.TAG, "list selected tag: " + string);
            Log.i(CheckUpdateFragment.TAG, "position: " + i);
            Log.i(CheckUpdateFragment.TAG, "id: " + j);
            if (!string.equals("panel") || CheckUpdateFragment.this.listFirmwarePanel.size() <= i) {
                return;
            }
            CheckUpdateFragment.this.filePostionSelected = i + 1;
            CheckUpdateFragment.this.positionListFirmwares = i;
            TextView textView = (TextView) CheckUpdateFragment.this.rootView.findViewById(R.id.text_updateInfo4);
            if (textView != null) {
                textView.setText(CheckUpdateFragment.this.listFirmwares.get(i).description);
            }
            view.setSelected(true);
            Log.i(CheckUpdateFragment.TAG, "filePostionSelected: " + CheckUpdateFragment.this.filePostionSelected);
        }
    }

    private void listFile() {
        boolean z;
        try {
            Log.i(TAG, "listFile, versionPanel:" + this.versionPanel + ", versionBootloader:" + this.versionBootloader);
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
                        int i3 = iArr[2];
                        if (i3 == 2) {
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
                        } else if (i3 == 3) {
                            ListFirmwares listFirmwares2 = new ListFirmwares();
                            listFirmwares2.name = "BLE Adapter, version 12.0.3.9";
                            listFirmwares2.description = "Только для Кировец. Кнопка с фиксацией";
                            listFirmwares2.fileName = R.raw.adapter_12_0_3_9;
                            listFirmwares2.startAddrFirmware = 0;
                            listFirmwares2.startAddrCrc = 1024;
                            listFirmwares2.endAddrCrc = 1035;
                            listFirmwares2.counter = 1;
                            listFirmwares2.isAddInfo = false;
                            this.listFirmwares.add(listFirmwares2);
                        }
                        ListFirmwares listFirmwares3 = new ListFirmwares();
                        listFirmwares3.name = "Modem Autoterm (ECO), version 2.0.2.15";
                        listFirmwares3.version = "2.0.2.15";
                        listFirmwares3.description = "";
                        listFirmwares3.fileName = -10;
                        listFirmwares3.startAddrFirmware = 49152;
                        listFirmwares3.startAddrCrc = 114688;
                        listFirmwares3.endAddrCrc = 114694;
                        listFirmwares3.counter = 1;
                        listFirmwares3.isAddInfo = false;
                        this.listFirmwares.add(listFirmwares3);
                    } else if (i2 != 126) {
                        z = false;
                    } else {
                        int i4 = iArr[2];
                        if (i4 == 30) {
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
                        } else if (i4 == 39) {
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
                        } else {
                            ListFirmwares listFirmwares15 = new ListFirmwares();
                            listFirmwares15.name = "Bootloader PU-28 (CAN2), version 13.3";
                            listFirmwares15.description = "";
                            listFirmwares15.fileName = R.raw.pu28_boot_13_3;
                            listFirmwares15.startAddrFirmware = 49152;
                            listFirmwares15.startAddrCrc = 114688;
                            listFirmwares15.endAddrCrc = 1048575;
                            listFirmwares15.counter = 1;
                            listFirmwares15.isAddInfo = false;
                            this.listFirmwares.add(listFirmwares15);
                            ListFirmwares listFirmwares16 = new ListFirmwares();
                            listFirmwares16.name = "PU-28 (CAN2), version 126.0.102.41";
                            listFirmwares16.description = "";
                            listFirmwares16.fileName = R.raw.pu28_126_0_102_41;
                            listFirmwares16.startAddrFirmware = 49152;
                            listFirmwares16.startAddrCrc = 114688;
                            listFirmwares16.endAddrCrc = 1048575;
                            listFirmwares16.counter = 1;
                            listFirmwares16.isAddInfo = false;
                            this.listFirmwares.add(listFirmwares16);
                            ListFirmwares listFirmwares17 = new ListFirmwares();
                            listFirmwares17.name = "Images PU-28 CAN2";
                            listFirmwares17.description = "";
                            listFirmwares17.fileName = -1;
                            listFirmwares17.startAddrFirmware = 49152;
                            listFirmwares17.startAddrCrc = 114688;
                            listFirmwares17.endAddrCrc = 1048575;
                            listFirmwares17.counter = 1;
                            listFirmwares17.isAddInfo = false;
                            this.listFirmwares.add(listFirmwares17);
                            ListFirmwares listFirmwares18 = new ListFirmwares();
                            listFirmwares18.name = "Firmware Binar-10 (34.0.3.9 12v)";
                            listFirmwares18.description = "";
                            listFirmwares18.fileName = R.raw.heater_34_0_3_9_12v;
                            listFirmwares18.startAddrFirmware = 32768;
                            listFirmwares18.startAddrCrc = 114688;
                            listFirmwares18.endAddrCrc = 1048575;
                            listFirmwares18.counter = 1;
                            listFirmwares18.isAddInfo = false;
                            this.listFirmwares.add(listFirmwares18);
                            ListFirmwares listFirmwares19 = new ListFirmwares();
                            listFirmwares19.name = "Firmware Binar-10 (34.0.3.9 24v)";
                            listFirmwares19.description = "";
                            listFirmwares19.fileName = R.raw.heater_34_0_3_9_24v;
                            listFirmwares19.startAddrFirmware = 32768;
                            listFirmwares19.startAddrCrc = 114688;
                            listFirmwares19.endAddrCrc = 1048575;
                            listFirmwares19.counter = 1;
                            listFirmwares19.isAddInfo = false;
                            this.listFirmwares.add(listFirmwares19);
                        }
                    }
                    z = true;
                } else {
                    int i5 = iArr[2];
                    if (i5 == 31 || i5 == 33) {
                        ListFirmwares listFirmwares20 = new ListFirmwares();
                        listFirmwares20.name = "Bootloader PU-28 (GEN3), version 14.3";
                        listFirmwares20.description = "";
                        listFirmwares20.fileName = R.raw.pu28_boot_14_3;
                        listFirmwares20.startAddrFirmware = 49152;
                        listFirmwares20.startAddrCrc = 114688;
                        listFirmwares20.endAddrCrc = 1048575;
                        listFirmwares20.counter = 1;
                        listFirmwares20.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares20);
                        ListFirmwares listFirmwares21 = new ListFirmwares();
                        listFirmwares21.name = "PU-28 (GEN3), version 8.0.31.50";
                        listFirmwares21.description = getString(R.string.update_description_31v41);
                        listFirmwares21.fileName = R.raw.pu28_8_0_31_50;
                        listFirmwares21.startAddrFirmware = 49152;
                        listFirmwares21.startAddrCrc = 114688;
                        listFirmwares21.endAddrCrc = 1048575;
                        listFirmwares21.counter = 1;
                        listFirmwares21.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares21);
                        if (iArr[3] < 50) {
                            ListFirmwares listFirmwares22 = new ListFirmwares();
                            listFirmwares22.name = "Images PU-28 GEN3 version < 50";
                            listFirmwares22.description = "";
                            listFirmwares22.fileName = -3;
                            listFirmwares22.startAddrFirmware = 49152;
                            listFirmwares22.startAddrCrc = 114688;
                            listFirmwares22.endAddrCrc = 1048575;
                            listFirmwares22.counter = 1;
                            listFirmwares22.isAddInfo = true;
                            this.listFirmwares.add(listFirmwares22);
                        } else {
                            ListFirmwares listFirmwares23 = new ListFirmwares();
                            listFirmwares23.name = "Images PU-28 GEN3 version > 49";
                            listFirmwares23.description = "";
                            listFirmwares23.fileName = -5;
                            listFirmwares23.startAddrFirmware = 49152;
                            listFirmwares23.startAddrCrc = 114688;
                            listFirmwares23.endAddrCrc = 1048575;
                            listFirmwares23.counter = 1;
                            listFirmwares23.isAddInfo = true;
                            this.listFirmwares.add(listFirmwares23);
                        }
                    } else if (i5 == 1) {
                        ListFirmwares listFirmwares24 = new ListFirmwares();
                        listFirmwares24.name = "PU-28 (TM), version 8.0.1.39";
                        listFirmwares24.description = "";
                        listFirmwares24.fileName = R.raw.pu28_8_0_3_39;
                        listFirmwares24.startAddrFirmware = 32768;
                        listFirmwares24.startAddrCrc = 114688;
                        listFirmwares24.endAddrCrc = 1048575;
                        listFirmwares24.counter = 1;
                        listFirmwares24.isAddInfo = false;
                        this.listFirmwares.add(listFirmwares24);
                        ListFirmwares listFirmwares25 = new ListFirmwares();
                        listFirmwares25.name = "Images PU-28 (TM)";
                        listFirmwares25.description = "";
                        listFirmwares25.fileName = -1;
                        listFirmwares25.startAddrFirmware = 32768;
                        listFirmwares25.startAddrCrc = 114688;
                        listFirmwares25.endAddrCrc = 1048575;
                        listFirmwares25.counter = 1;
                        listFirmwares25.isAddInfo = false;
                        this.listFirmwares.add(listFirmwares25);
                    } else if (i5 == 3) {
                        ListFirmwares listFirmwares26 = new ListFirmwares();
                        listFirmwares26.name = "PU-28 (GEN1), version 8.0.3.39";
                        listFirmwares26.description = "";
                        listFirmwares26.fileName = R.raw.pu28_8_0_3_39;
                        listFirmwares26.startAddrFirmware = 32768;
                        listFirmwares26.startAddrCrc = 114688;
                        listFirmwares26.endAddrCrc = 1048575;
                        listFirmwares26.counter = 1;
                        listFirmwares26.isAddInfo = false;
                        this.listFirmwares.add(listFirmwares26);
                        ListFirmwares listFirmwares27 = new ListFirmwares();
                        listFirmwares27.name = "Images PU-28 (GEN1)";
                        listFirmwares27.description = "";
                        listFirmwares27.fileName = -1;
                        listFirmwares27.startAddrFirmware = 32768;
                        listFirmwares27.startAddrCrc = 114688;
                        listFirmwares27.endAddrCrc = 1048575;
                        listFirmwares27.counter = 1;
                        listFirmwares27.isAddInfo = false;
                        this.listFirmwares.add(listFirmwares27);
                    } else {
                        z = false;
                    }
                    z = true;
                }
                ListFirmwares listFirmwares28 = new ListFirmwares();
                listFirmwares28.name = "Images PU-28 GEN3 from file";
                listFirmwares28.description = "";
                listFirmwares28.fileName = 0;
                listFirmwares28.startAddrFirmware = 49152;
                listFirmwares28.startAddrCrc = 114688;
                listFirmwares28.endAddrCrc = 1048575;
                listFirmwares28.counter = 1;
                listFirmwares28.isAddInfo = true;
                this.listFirmwares.add(listFirmwares28);
                this.listFirmwarePanel.clear();
                for (int i6 = 0; i6 < this.listFirmwares.size(); i6++) {
                    this.listFirmwarePanel.add(this.listFirmwares.get(i6).name);
                }
            }
            if (z) {
                return;
            }
            this.listFirmwares.clear();
            String str2 = this.versionBootloader;
            if (str2 != null) {
                if (str2.equals("1.0") || this.versionBootloader.equals("1.1")) {
                    ListFirmwares listFirmwares29 = new ListFirmwares();
                    listFirmwares29.name = "BLE Adapter, version 12.0.2.9";
                    listFirmwares29.description = "";
                    listFirmwares29.fileName = R.raw.adapter_12_0_2_9;
                    listFirmwares29.startAddrFirmware = 0;
                    listFirmwares29.startAddrCrc = 1024;
                    listFirmwares29.endAddrCrc = 1035;
                    listFirmwares29.counter = 1;
                    listFirmwares29.isAddInfo = false;
                    this.listFirmwares.add(listFirmwares29);
                    ListFirmwares listFirmwares30 = new ListFirmwares();
                    listFirmwares30.name = "Modem Autoterm (ECO), version 2.0.2.15";
                    listFirmwares30.version = "2.0.2.15";
                    listFirmwares30.description = "";
                    listFirmwares30.fileName = -10;
                    listFirmwares30.startAddrFirmware = 49152;
                    listFirmwares30.startAddrCrc = 114688;
                    listFirmwares30.endAddrCrc = 114694;
                    listFirmwares30.counter = 1;
                    listFirmwares30.isAddInfo = false;
                    this.listFirmwares.add(listFirmwares30);
                } else {
                    int i7 = this.versionBootloaderA;
                    if (i7 == 13) {
                        ListFirmwares listFirmwares31 = new ListFirmwares();
                        listFirmwares31.name = "Bootloader PU-28 (CAN2), version 13.3";
                        listFirmwares31.description = "";
                        listFirmwares31.fileName = R.raw.pu28_boot_13_3;
                        listFirmwares31.startAddrFirmware = 49152;
                        listFirmwares31.startAddrCrc = 114688;
                        listFirmwares31.endAddrCrc = 1048575;
                        listFirmwares31.counter = 1;
                        listFirmwares31.isAddInfo = false;
                        this.listFirmwares.add(listFirmwares31);
                        ListFirmwares listFirmwares32 = new ListFirmwares();
                        listFirmwares32.name = "PU-28 (CAN2), version 126.0.102.41";
                        listFirmwares32.description = "";
                        listFirmwares32.fileName = R.raw.pu28_126_0_102_41;
                        listFirmwares32.startAddrFirmware = 49152;
                        listFirmwares32.startAddrCrc = 114688;
                        listFirmwares32.endAddrCrc = 1048575;
                        listFirmwares32.counter = 1;
                        listFirmwares32.isAddInfo = false;
                        this.listFirmwares.add(listFirmwares32);
                        ListFirmwares listFirmwares33 = new ListFirmwares();
                        listFirmwares33.name = "Images PU-28 CAN2";
                        listFirmwares33.description = "";
                        listFirmwares33.fileName = -1;
                        listFirmwares33.startAddrFirmware = 49152;
                        listFirmwares33.startAddrCrc = 114688;
                        listFirmwares33.endAddrCrc = 1048575;
                        listFirmwares33.counter = 1;
                        listFirmwares33.isAddInfo = false;
                        this.listFirmwares.add(listFirmwares33);
                    } else if (i7 == 14) {
                        ListFirmwares listFirmwares34 = new ListFirmwares();
                        listFirmwares34.name = "Bootloader PU-28 (GEN3), version 14.3";
                        listFirmwares34.description = "";
                        listFirmwares34.fileName = R.raw.pu28_boot_14_3;
                        listFirmwares34.startAddrFirmware = 49152;
                        listFirmwares34.startAddrCrc = 114688;
                        listFirmwares34.endAddrCrc = 1048575;
                        listFirmwares34.counter = 1;
                        listFirmwares34.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares34);
                        ListFirmwares listFirmwares35 = new ListFirmwares();
                        listFirmwares35.name = "PU-28 (GEN3), version 8.0.31.50";
                        listFirmwares35.description = getString(R.string.update_description_31v41);
                        listFirmwares35.fileName = R.raw.pu28_8_0_31_50;
                        listFirmwares35.startAddrFirmware = 49152;
                        listFirmwares35.startAddrCrc = 114688;
                        listFirmwares35.endAddrCrc = 1048575;
                        listFirmwares35.counter = 1;
                        listFirmwares35.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares35);
                        ListFirmwares listFirmwares36 = new ListFirmwares();
                        listFirmwares36.name = "Images PU-28 GEN3 version > 49";
                        listFirmwares36.description = "";
                        listFirmwares36.fileName = -5;
                        listFirmwares36.startAddrFirmware = 49152;
                        listFirmwares36.startAddrCrc = 114688;
                        listFirmwares36.endAddrCrc = 1048575;
                        listFirmwares36.counter = 1;
                        listFirmwares36.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares36);
                    } else if (i7 == 15) {
                        ListFirmwares listFirmwares37 = new ListFirmwares();
                        listFirmwares37.name = "Bootloader PU-28 (CAN3), version 15.3";
                        listFirmwares37.description = "";
                        listFirmwares37.fileName = R.raw.pu28_boot_15_3;
                        listFirmwares37.startAddrFirmware = 49152;
                        listFirmwares37.startAddrCrc = 114688;
                        listFirmwares37.endAddrCrc = 1048575;
                        listFirmwares37.counter = 1;
                        listFirmwares37.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares37);
                        ListFirmwares listFirmwares38 = new ListFirmwares();
                        listFirmwares38.name = "PU-28 (CAN3), version 126.0.30.50 Canada";
                        listFirmwares38.description = "";
                        listFirmwares38.fileName = R.raw.pu28_126_0_30_50_canada;
                        listFirmwares38.startAddrFirmware = 49152;
                        listFirmwares38.startAddrCrc = 114688;
                        listFirmwares38.endAddrCrc = 1048575;
                        listFirmwares38.counter = 1;
                        listFirmwares38.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares38);
                        ListFirmwares listFirmwares39 = new ListFirmwares();
                        listFirmwares39.name = "Images PU-28 CAN3";
                        listFirmwares39.description = "";
                        listFirmwares39.fileName = -3;
                        listFirmwares39.startAddrFirmware = 49152;
                        listFirmwares39.startAddrCrc = 114688;
                        listFirmwares39.endAddrCrc = 1048575;
                        listFirmwares39.counter = 1;
                        listFirmwares39.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares39);
                        ListFirmwares listFirmwares40 = new ListFirmwares();
                        listFirmwares40.name = "Images PU-28 CAN3 version > 49";
                        listFirmwares40.description = "";
                        listFirmwares40.fileName = -5;
                        listFirmwares40.startAddrFirmware = 49152;
                        listFirmwares40.startAddrCrc = 114688;
                        listFirmwares40.endAddrCrc = 1048575;
                        listFirmwares40.counter = 1;
                        listFirmwares40.isAddInfo = true;
                        this.listFirmwares.add(listFirmwares40);
                    }
                }
                z = true;
            }
            if (!z) {
                ListFirmwares listFirmwares41 = new ListFirmwares();
                listFirmwares41.name = "BLE Adapter, version 12.0.2.9";
                listFirmwares41.description = "";
                listFirmwares41.fileName = R.raw.adapter_12_0_2_9;
                listFirmwares41.startAddrFirmware = 0;
                listFirmwares41.startAddrCrc = 1024;
                listFirmwares41.endAddrCrc = 1035;
                listFirmwares41.counter = 1;
                listFirmwares41.isAddInfo = false;
                this.listFirmwares.add(listFirmwares41);
                ListFirmwares listFirmwares42 = new ListFirmwares();
                listFirmwares42.name = "PU-28, version 8.0.3.39";
                listFirmwares42.description = "";
                listFirmwares42.fileName = R.raw.pu28_8_0_3_39;
                listFirmwares42.startAddrFirmware = 32768;
                listFirmwares42.startAddrCrc = 114688;
                listFirmwares42.endAddrCrc = 1048575;
                listFirmwares42.counter = 1;
                listFirmwares42.isAddInfo = false;
                this.listFirmwares.add(listFirmwares42);
                ListFirmwares listFirmwares43 = new ListFirmwares();
                listFirmwares43.name = "Images PU-28 GEN1";
                listFirmwares43.description = "";
                listFirmwares43.fileName = -1;
                listFirmwares43.startAddrFirmware = 32768;
                listFirmwares43.startAddrCrc = 114688;
                listFirmwares43.endAddrCrc = 1048575;
                listFirmwares43.counter = 1;
                listFirmwares43.isAddInfo = false;
                this.listFirmwares.add(listFirmwares43);
                ListFirmwares listFirmwares44 = new ListFirmwares();
                listFirmwares44.name = "Images PU-28 GEN2";
                listFirmwares44.description = "";
                listFirmwares44.fileName = -1;
                listFirmwares44.startAddrFirmware = 49152;
                listFirmwares44.startAddrCrc = 114688;
                listFirmwares44.endAddrCrc = 1048575;
                listFirmwares44.counter = 1;
                listFirmwares44.isAddInfo = false;
                this.listFirmwares.add(listFirmwares44);
                ListFirmwares listFirmwares45 = new ListFirmwares();
                listFirmwares45.name = "Modem Autoterm (ECO), version 2.0.2.15";
                listFirmwares45.version = "2.0.2.15";
                listFirmwares45.description = "";
                listFirmwares45.fileName = -10;
                listFirmwares45.startAddrFirmware = 49152;
                listFirmwares45.startAddrCrc = 114688;
                listFirmwares45.endAddrCrc = 114694;
                listFirmwares45.counter = 1;
                listFirmwares45.isAddInfo = false;
                this.listFirmwares.add(listFirmwares45);
            }
            ListFirmwares listFirmwares46 = new ListFirmwares();
            listFirmwares46.name = "Images PU-28 GEN3 from file";
            listFirmwares46.description = "";
            listFirmwares46.fileName = 0;
            listFirmwares46.startAddrFirmware = 49152;
            listFirmwares46.startAddrCrc = 114688;
            listFirmwares46.endAddrCrc = 1048575;
            listFirmwares46.counter = 1;
            listFirmwares46.isAddInfo = true;
            this.listFirmwares.add(listFirmwares46);
            this.listFirmwarePanel.clear();
            for (int i8 = 0; i8 < this.listFirmwares.size(); i8++) {
                this.listFirmwarePanel.add(this.listFirmwares.get(i8).name);
            }
        } catch (Exception e) {
            e.printStackTrace();
            Log.e(TAG, "listFile, exception: " + e);
        }
    }

    private void checkFile() {
        File[] fileArrListFiles = new File(Environment.getExternalStorageDirectory().toString() + "/Autoterm/").listFiles();
        if (fileArrListFiles == null) {
            Log.i(TAG, "create folders");
            File file = new File(Environment.getExternalStorageDirectory(), "Autoterm");
            boolean zExists = file.exists();
            if (!zExists) {
                zExists = file.mkdir();
            }
            if (zExists) {
                File file2 = new File(Environment.getExternalStorageDirectory() + "/Autoterm", "Panel");
                zExists = file2.exists();
                if (!zExists) {
                    zExists = file2.mkdir();
                }
                if (zExists) {
                    File file3 = new File(Environment.getExternalStorageDirectory() + "/Autoterm/Panel", "Firmwares");
                    zExists = file3.exists();
                    if (!zExists) {
                        zExists = file3.mkdir();
                    }
                    if (zExists) {
                        File file4 = new File(Environment.getExternalStorageDirectory() + "/Autoterm/Panel", "Images");
                        zExists = file4.exists();
                        if (!zExists) {
                            zExists = file4.mkdir();
                        }
                    }
                }
            }
            Log.i(TAG, "result: " + zExists);
            return;
        }
        Log.i(TAG, "filesArray: " + Arrays.toString(fileArrListFiles));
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
        Log.i(TAG, "startAddr: " + this.startAddr);
        Log.i(TAG, "endAddr: " + this.endAddr);
        Log.i(TAG, "length: " + i8);
        Log.i(TAG, "crc: " + i4);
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
        if (i9 == 255 || i9 == 0) {
            this.typeFirmwareDevice = -1;
        }
        Log.i(TAG, "typeFirmwareDevice: " + this.typeFirmwareDevice);
        Log.i(TAG, "version: " + this.version[0] + "." + this.version[1] + "." + this.version[2] + "." + this.version[3]);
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

    private void readBin(InputStream inputStream) {
        try {
            int iAvailable = inputStream.available();
            byte[] bArr = new byte[iAvailable];
            inputStream.read(bArr);
            this.endAddr = this.startAddr + iAvailable;
            for (int i = 0; i < iAvailable; i++) {
                this.PicMemory[this.startAddr + i] = bArr[i];
            }
            Log.i(TAG, "startAddr: " + this.startAddr);
            Log.i(TAG, "endAddr: " + this.endAddr);
            Log.i(TAG, "length: " + (this.endAddr - this.startAddr));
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
        this.activity.runOnUiThread(new Runnable() { // from class: com.ddinform.advers.tablet.update.CheckUpdateFragment$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1041x2d1cb519(z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$enableMainButtons$54$com-ddinform-advers-tablet-update-CheckUpdateFragment, reason: not valid java name */
    /* synthetic */ void m1041x2d1cb519(boolean z) {
        TextView textView = (TextView) this.rootView.findViewById(R.id.btn_update_fragment_update);
        if (textView != null) {
            textView.setEnabled(z);
            if (z) {
                textView.setAlpha(1.0f);
            } else {
                textView.setAlpha(0.3f);
            }
        }
    }

    public void onClickCancel() {
        CheckUpdateFragment checkUpdateFragment = (CheckUpdateFragment) getActivity().getSupportFragmentManager().findFragmentByTag("UPDATE_FRAGMENT");
        if (checkUpdateFragment != null) {
            hideFragment(checkUpdateFragment);
        }
        getActivity().getSupportFragmentManager().beginTransaction().setCustomAnimations(android.R.animator.fade_in, android.R.animator.fade_out);
    }

    public void hideFragment(Fragment fragment) {
        FragmentTransaction fragmentTransactionBeginTransaction = getActivity().getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.setCustomAnimations(android.R.animator.fade_in, android.R.animator.fade_out);
        fragmentTransactionBeginTransaction.hide(fragment);
        Log.d("Shown", "Hide");
        fragmentTransactionBeginTransaction.commit();
    }
}
