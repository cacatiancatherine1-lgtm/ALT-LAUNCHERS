package com.altlauncher.afk;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private String currentTab = "Home";
    private String selectedVersion = "1.21.1";
    private String selectedLoader = "Fabric";
    private String selectedAccount = "ALT_AFK";
    private boolean afkModeEnabled = false;

    private TextView tvStatus;
    private TextView tvAccount;
    private TextView tvInstanceTitle;
    private TextView tvInstanceSub;
    private TextView chipVersion;
    private TextView chipLoader;

    private Button btnHome;
    private Button btnVersions;
    private Button btnMods;
    private Button btnAccounts;
    private Button btnSettings;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.fragment_alt_launcher);

        applySafeInsets();
        bindViews();
        wireLeftTabs();
        wireRightActions();
        wireBottomBar();
        refreshUi();
    }

    private void applySafeInsets() {
        View root = findViewById(R.id.alt_root);
        View topBar = findViewById(R.id.top_bar);
        View bottomBar = findViewById(R.id.bottom_bar);

        if (root != null) {
            ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
                Insets bars = insets.getInsets(
                        WindowInsetsCompat.Type.statusBars()
                                | WindowInsetsCompat.Type.navigationBars()
                                | WindowInsetsCompat.Type.displayCutout()
                );
                if (topBar != null) {
                    topBar.setPadding(
                            bars.left + dp(12),
                            bars.top + dp(6),
                            bars.right + dp(12),
                            dp(6)
                    );
                }
                if (bottomBar != null) {
                    bottomBar.setPadding(
                            bars.left,
                            0,
                            bars.right,
                            bars.bottom
                    );
                }
                return insets;
            });
        }
    }

    private void bindViews() {
        tvStatus = findViewById(R.id.tv_alt_status);
        tvAccount = findViewById(R.id.tv_alt_account);
        tvInstanceTitle = findViewById(R.id.tv_instance_title);
        tvInstanceSub = findViewById(R.id.tv_instance_sub);

        chipVersion = findViewById(R.id.chip_version);
        chipLoader = findViewById(R.id.chip_loader);

        btnHome = findViewById(R.id.btn_home);
        btnVersions = findViewById(R.id.btn_versions);
        btnMods = findViewById(R.id.btn_mods);
        btnAccounts = findViewById(R.id.btn_accounts);
        btnSettings = findViewById(R.id.btn_settings);
    }

    private void wireLeftTabs() {
        if (btnHome != null) btnHome.setOnClickListener(v -> selectTab("Home"));
        if (btnVersions != null) btnVersions.setOnClickListener(v -> showVersionPicker());
        if (btnMods != null) btnMods.setOnClickListener(v -> showModsDialog());
        if (btnAccounts != null) btnAccounts.setOnClickListener(v -> showAccountDialog());
        if (btnSettings != null) btnSettings.setOnClickListener(v -> showSettingsDialog());
    }

    private void wireRightActions() {
        Button btnProfiles = findViewById(R.id.btn_profiles);
        Button btnSkins = findViewById(R.id.btn_skins);
        Button btnHud = findViewById(R.id.btn_hud);
        Button btnImport = findViewById(R.id.btn_import);

        if (btnProfiles != null) {
            btnProfiles.setOnClickListener(v -> showInfoDialog(
                    "ALT LAUNCHER • Profiles",
                    "Active Profile: " + selectedAccount + "\nLoader: " + selectedLoader + " (" + selectedVersion + ")\nAFK Wakelock: " + (afkModeEnabled ? "ON" : "OFF")
            ));
        }
        if (btnSkins != null) {
            btnSkins.setOnClickListener(v -> toast("Skin preview slot ready for " + selectedAccount));
        }
        if (btnHud != null) {
            btnHud.setOnClickListener(v -> showInfoDialog(
                    "ALT HUD Preset",
                    "FPS, CPS, Coordinates, Keystrokes, at AFK Timer nakahanda para sa Fabric client overlay."
            ));
        }
        if (btnImport != null) {
            btnImport.setOnClickListener(v -> toast("Import .mrpack / Fabric mods: coming next"));
        }
    }

    private void wireBottomBar() {
        if (chipVersion != null) chipVersion.setOnClickListener(v -> showVersionPicker());
        if (chipLoader != null) chipLoader.setOnClickListener(v -> toggleLoader());

        Button btnPlay = findViewById(R.id.btn_alt_play);
        if (btnPlay != null) {
            btnPlay.setOnClickListener(v -> {
                afkModeEnabled = !afkModeEnabled;
                selectTab("Home");
                refreshUi();
                toast(afkModeEnabled
                        ? "ALT AFK Mode armed for " + selectedVersion
                        : "ALT LAUNCHER standby");
            });
        }
    }

    private void selectTab(String tab) {
        currentTab = tab;
        refreshUi();
    }

    private void toggleLoader() {
        selectedLoader = "Fabric".equals(selectedLoader) ? "Vanilla" : "Fabric";
        refreshUi();
    }

    private void showVersionPicker() {
        selectTab("Versions");
        String[] versions = {"1.21.1", "1.21.4", "1.20.4", "1.8.9"};
        new AlertDialog.Builder(this)
                .setTitle("ALT LAUNCHER • Versions")
                .setItems(versions, (dialog, which) -> {
                    selectedVersion = versions[which];
                    selectTab("Home");
                })
                .show();
    }

    private void showModsDialog() {
        selectTab("Mods");
        String[] mods = {"Sodium (Optimize)", "Lithium (Server/Tick)", "ALT AFK Guard (HUD)"};
        boolean[] checked = {true, true, afkModeEnabled};
        new AlertDialog.Builder(this)
                .setTitle("ALT LAUNCHER • Mods")
                .setMultiChoiceItems(mods, checked, (d, i, isChecked) -> checked[i] = isChecked)
                .setPositiveButton("Save", (d, w) -> {
                    afkModeEnabled = checked[2];
                    selectTab("Home");
                })
                .setNegativeButton("Close", (d, w) -> selectTab("Home"))
                .show();
    }

    private void showAccountDialog() {
        selectTab("Accounts");
        String[] accounts = {"ALT_AFK", "ALT_MAIN_01", "Offline_Alt"};
        new AlertDialog.Builder(this)
                .setTitle("ALT LAUNCHER • Accounts")
                .setItems(accounts, (dialog, which) -> {
                    selectedAccount = accounts[which];
                    selectTab("Home");
                })
                .show();
    }

    private void showSettingsDialog() {
        selectTab("Settings");
        showInfoDialog(
                "ALT LAUNCHER • AFK Settings",
                "• Keep screen / CPU awake during AFK\n• Auto-reconnect hook: Ready\n• Runtime target: Java 21"
        );
    }

    private void showInfoDialog(String title, String message) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }

    private void refreshUi() {
        if (tvAccount != null) tvAccount.setText(selectedAccount);
        if (chipVersion != null) chipVersion.setText(selectedVersion);
        if (chipLoader != null) chipLoader.setText(selectedLoader);

        if (tvInstanceTitle != null) {
            tvInstanceTitle.setText("ALT Client • " + selectedVersion);
        }
        if (tvInstanceSub != null) {
            String modeText = afkModeEnabled ? "AFK Armed" : "Ready";
            tvInstanceSub.setText(selectedLoader + " + " + modeText + " (" + currentTab + ")");
        }
        if (tvStatus != null) {
            tvStatus.setText(afkModeEnabled ? "● AFK READY" : "● READY");
        }

        setTabStyle(btnHome, "Home".equals(currentTab));
        setTabStyle(btnVersions, "Versions".equals(currentTab));
        setTabStyle(btnMods, "Mods".equals(currentTab));
        setTabStyle(btnAccounts, "Accounts".equals(currentTab));
        setTabStyle(btnSettings, "Settings".equals(currentTab));
    }

    private void setTabStyle(Button button, boolean active) {
        if (button == null) return;
        button.setBackgroundResource(active ? R.drawable.bg_alt_play : R.drawable.bg_alt_card);
    }

    private int dp(int value) {
        return Math.round(value * getResources().getDisplayMetrics().density);
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
