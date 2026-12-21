com.ashmeet.hyperlauncher.screens.home paketi

import android.annotation.SuppressLint
import android.content.SharedPreferences
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Build
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Folder
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.Videocam
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LoadingIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ashmeet.hyperlauncher.instances.DisplayInstance
import com.ashmeet.hyperlauncher.instances.InstanceIconProvider
import com.ashmeet.hyperlauncher.instances.Instances
import com.ashmeet.hyperlauncher.authenticator.accounts.Account
import com.ashmeet.hyperlauncher.authenticator.accounts.Accounts
import com.ashmeet.hyperlauncher.components.button.MineButton
import com.ashmeet.hyperlauncher.extra.ExtraConstants
import com.ashmeet.hyperlauncher.extra.ExtraCore
import com.ashmeet.hyperlauncher.extra.ExtraListener
import com.ashmeet.hyperlauncher.screens.settings.layouts.CardPosition
import com.ashmeet.hyperlauncher.screens.settings.layouts.SettingsCard
import com.ashmeet.hyperlauncher.screens.settings.preferences.LauncherPreferences
import com.ashmeet.hyperlauncher.screens.settings.preferences.SettingsActionItem
import com.ashmeet.hyperlauncher.theme.PojavTheme
import com.ashmeet.hyperlauncher.utils.SkinUtils
import com.ashmeet.hyperlauncher.utils.drawable.rememberDrawablePainter
import com.ashmeet.hyperlauncher.utils.translation.translatedText
import net.ashmeet.hyperlauncher.R

@SuppressLint("LocalContextResourcesRead")
@Composable
fun MainMenuFragmentCompose(
    onAboutClick: () -> Birim,
    onSocialMediaClick: () -> Birim,
    onCustomControlsClick: () -> Birim,
    onInstallJarClick: () -> Birim,
    onShareLogsClick: () -> Birim,
    onOpenFilesClick: () -> Birim,
    onEditProfileClick: (DisplayInstance?) -> Birim,
    onPlayClick: () -> Birim,
    onVersionSpinnerClick: () -> Birim,
    onAccountManagerClick: () -> Birim,
    onContentInstallerClick: () -> Birim = {},
    onInstanceDirectoryClick: () -> Birim = {},
    onRecordingsGalleryClick: () -> Unit = {},
) {
    val context = LocalContext.current
    val isPreview = LocalInspectionMode.current
    var launcherBgPath by remember { mutableStateOf(LauncherPreferences.PREF_LAUNCHER_BACKGROUND_PATH) }
    val hasBackground = launcherBgPath != null
    val backgroundTransparency = if (hasBackground) 0.5f else 1f
    var hideActionButtons by remember { mutableStateOf(LauncherPreferences.PREF_HIDE_SIDEBAR) }

    var selectedInstance by remember {
        mutableStateOf(
            if (isPreview) null
            aksi takdirde, Instances.loadSelectedInstance() yöntemini deneyin ve bir istisna yakalayın (_: Exception) ve null değerini girin.
        )
    }

    eğer (!isPreview) {
        DisposableEffect(Unit) {
            val listener = SharedPreferences.OnSharedPreferenceChangeListener { _, key ->
                if (key == "hide_sidebar") {
                    hideActionButtons = LauncherPreferences.prefs.getBoolean("hide_sidebar", false)
                }
                if (key == "launcher_background_path") {
                    launcherBgPath = LauncherPreferences.prefs.getString("launcher_background_path", null)
                }
                if (key == LauncherPreferences.PREF_KEY_CURRENT_INSTANCE) {
                    selectedInstance = try { Instances.loadSelectedInstance() } catch (_: Exception) { null }
                }
            }
            LauncherPreferences.prefs.registerOnSharedPreferenceChangeListener(listener)
            onDispose {
                LauncherPreferences.prefs.unregisterOnSharedPreferenceChangeListener(listener)
            }
        }
    }

    Yan Etki {
        eğer (!isPreview) {
            val instance = try { Instances.loadSelectedInstance() } catch (_: Exception) { null }
            eğer (selectedInstance != instance) {
                selectedInstance = örnek
            }
        }
    }

    var currentAccount by remember {
        mutableStateOf(if (isPreview) null else Accounts.getCurrent())
    }

    DisposableEffect(Unit) {
        if (isPreview) return@DisposableEffect onDispose {}

        val accountListener = ExtraListener<Any> { _, _ ->
            currentAccount = Accounts.getCurrent()
            yanlış
        }

        ExtraCore.addExtraListener(ExtraConstants.REFRESH_ACCOUNT_SPINNER, accountListener)

        onDispose {
            ExtraCore.removeExtraListenerFromValue(ExtraConstants.REFRESH_ACCOUNT_SPINNER, accountListener)
        }
    }

    val skinHead by SkinUtils.rememberSkinHead2D(currentAccount)

    val instanceIcon = remember(selectedInstance) {
        Eğer önizleme mevcut değilse ve seçili örnek boş değilse,
            InstanceIconProvider.fetchIcon(context.resources, selectedInstance!!)
        } aksi halde {
            null
        }
    }

    val headInteractionSource = remember { MutableInteractionSource() }
    val isHeadPressed by headInteractionSource.collectIsPressedAsState()
    val headScale by animateFloatAsState(
        hedefDeğer = eğer (kafa basılıysa) 0,92f, aksi halde 1f,
        animationSpec = spring(
            sönümlemeOranı = Yay.SönümlemeOranıOrtaSıçramalı,
            sertlik = Yay.DüşükSertlik
        ),
        etiket = "headScale"
    )

    Yüzey(
        değiştirici = Değiştirici.fillMaxSize(),
        renk = eğer (arka plan varsa) Renk.Şeffaf değilse MalzemeTeması.renkŞeması.yüzey.kopyala(alfa = 0.1f),
        contentColor = MaterialTheme.colorScheme.onBackground,
        tonalElevation = 3dp
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val isPortrait = maksimum Yükseklik > maksimum Genişlik

            eğer (dikey ise) {
                Sütun(
                    değiştirici = Değiştirici
                        .fillMaxSize()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Sütun(
                        değiştirici = Değiştirici
                            .fillMaxWidth()
                            .weight(1f)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        ActionCardsContent(
                            hideActionButtons = hideActionButtons,
                            isPortrait = isPortrait,
                            onAboutClick = onAboutClick,
                            onSocialMediaClick = onSocialMediaClick,
                            onCustomControlsClick = onCustomControlsClick,
                            onContentInstallerClick = onContentInstallerClick,
                            onInstanceDirectoryClick = onInstanceDirectoryClick,
                            onRecordingsGalleryClick = onRecordingsGalleryClick,
                            onInstallJarClick = onInstallJarClick,
                            onShareLogsClick = onShareLogsClick,
                            onOpenFilesClick = onOpenFilesClick
                        )
                    }
                    SidebarCardContent(
                        değiştirici = Değiştirici.fillMaxWidth(),
                        hasBackground = hasBackground,
                        backgroundTransparency = backgroundTransparency,
                        headScale = headScale,
                        headInteractionSource = headInteractionSource,
                        currentAccount = currentAccount,
                        skinHead = skinHead,
                        instanceIcon = instanceIcon,
                        selectedInstance = selectedInstance,
                        onAccountManagerClick = onAccountManagerClick,
                        onVersionSpinnerClick = onVersionSpinnerClick,
                        onEditProfileClick = onEditProfileClick,
                        onPlayClick = onPlayClick,
                        showHead = false
                    )
                }
            } aksi halde {
                Kutu(
                    değiştirici = Değiştirici
                        .fillMaxSize()
                ) {
                    Satır(
                        değiştirici = Değiştirici
                            .fillMaxSize()
                            .padding(12.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        val rightSidebarWidth = 260.dp
                        eğer (!hideActionButtons) {
                            Sütun(
                                değiştirici = Değiştirici
                                    .fillMaxHeight()
                                    .weight(1f)
                                    .padding(end = 8dp)
                                    .verticalScroll(rememberScrollState()),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                ActionCardsContent(
                                    hideActionButtons = hideActionButtons,
                                    isPortrait = isPortrait,
                                    onAboutClick = onAboutClick,
                                    onSocialMediaClick = onSocialMediaClick,
                                    onCustomControlsClick = onCustomControlsClick,
                                    onContentInstallerClick = onContentInstallerClick,
                                    onInstanceDirectoryClick = onInstanceDirectoryClick,
                                    onRecordingsGalleryClick = onRecordingsGalleryClick,
                                    onInstallJarClick = onInstallJarClick,
                                    onShareLogsClick = onShareLogsClick,
                                    onOpenFilesClick = onOpenFilesClick
                                )
                            }
                        } aksi halde {
                            Spacer(modifier = Modifier.weight(1f))
                        }

                        SidebarCardContent(
                            değiştirici = Değiştirici
                                .width(rightSidebarWidth)
                                .fillMaxHeight(),
                            hasBackground = hasBackground,
                            backgroundTransparency = backgroundTransparency,
                            headScale = headScale,
                            headInteractionSource = headInteractionSource,
                            currentAccount = currentAccount,
                            skinHead = skinHead,
                            instanceIcon = instanceIcon,
                            selectedInstance = selectedInstance,
                            onAccountManagerClick = onAccountManagerClick,
                            onVersionSpinnerClick = onVersionSpinnerClick,
                            onEditProfileClick = onEditProfileClick,
                            onPlayClick = onPlayClick
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ActionCardsContent(
    hideActionButtons: Boolean,
    isPortrait: Mantıksal,
    onAboutClick: () -> Birim,
    onSocialMediaClick: () -> Birim,
    onCustomControlsClick: () -> Birim,
    onContentInstallerClick: () -> Birim,
    onInstanceDirectoryClick: () -> Birim,
    onRecordingsGalleryClick: () -> Birim,
    onInstallJarClick: () -> Birim,
    onShareLogsClick: () -> Birim,
    onOpenFilesClick: () -> Birim
) {
    eğer (!hideActionButtons) {
        Sütun(
            değiştirici = Değiştirici
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            ActionCard(
                değiştirici = Değiştirici
                    .fillMaxWidth()
                    .height(60.dp),
                başlık = translatedText(stringResource(R.string.home_about)),
                simge = Icons.Rounded.Info,
                konum = CardPosition.TOP,
                onClick = onAboutClick
            )
            ActionCard(
                değiştirici = Değiştirici
                    .fillMaxWidth()
                    .height(60.dp),
                başlık = translatedText(stringResource(id = R.string.mcl_button_social_media)),
                simge = Icons.Rounded.Share,
                konum = CardPosition.ORTA,
                onClick = onSocialMediaClick
            )

            ActionCard(
                değiştirici = Değiştirici
                    .fillMaxWidth()
                    .height(60.dp),
                başlık = translatedText(stringResource(id = R.string.mcl_option_customcontrol)),
                simge = Icons.Rounded.Build,
                konum = CardPosition.ORTA,
                onClick = onCustomControlsClick
            )

            eğer (dikey ise) {
                ActionCard(
                    değiştirici = Değiştirici
                        .fillMaxWidth()
                        .height(60.dp),
                    başlık = translatedText(stringResource(R.string.home_content_installer)),
                    simge = Icons.Rounded.Download,
                    konum = CardPosition.ORTA,
                    onClick = onContentInstallerClick
                )
                ActionCard(
                    değiştirici = Değiştirici
                        .fillMaxWidth()
                        .height(60.dp),
                    başlık = translatedText(stringResource(R.string.home_instance_directory)),
                    simge = Icons.Rounded.Folder,
                    konum = CardPosition.ORTA,
                    onClick = onInstanceDirectoryClick
                )
                ActionCard(
                    değiştirici = Değiştirici
                        .fillMaxWidth()
                        .height(60.dp),
                    başlık = translatedText(stringResource(R.string.home_recordings_gallery)),
                    simge = Icons.Rounded.Videocam,
                    konum = CardPosition.ORTA,
                    onClick = onRecordingsGalleryClick
                )
            }

            ActionCard(
                değiştirici = Değiştirici
                    .fillMaxWidth()
                    .height(60.dp),
                başlık = translatedText(stringResource(id = R.string.main_install_jar_file)),
                simge = Icons.Rounded.Add,
                konum = CardPosition.ORTA,
                onClick = onInstallJarClick
            )
            ActionCard(
                değiştirici = Değiştirici
                    .fillMaxWidth()
                    .height(60.dp),
                başlık = translatedText(stringResource(id = R.string.main_share_logs)),
                simge = Icons.AutoMirrored.Rounded.Send,
                konum = CardPosition.ORTA,
                onClick = onShareLogsClick
            )
            ActionCard(
                değiştirici = Değiştirici
                    .fillMaxWidth()
                    .height(60.dp),
                başlık = translatedText(stringResource(id = R.string.mcl_button_open_directory)),
                simge = Icons.Rounded.Search,
                konum = CardPosition.BOTTOM,
                onClick = onOpenFilesClick
            )
        }
    }
}

@Composable
private fun SidebarCardContent(
    değiştirici: Değiştirici = Değiştirici,
    hasBackground: Boolean,
    backgroundTransparency: Float,
    headScale: Float,
    headInteractionSource: MutableInteractionSource,
    currentAccount: Hesap?,
    skinHead: android.graphics.Bitmap?,
    instanceIcon: android.graphics.drawable.Drawable?,
    selectedInstance: DisplayInstance?,
    onAccountManagerClick: () -> Birim,
    onVersionSpinnerClick: () -> Birim,
    onEditProfileClick: (DisplayInstance?) -> Birim,
    onPlayClick: () -> Birim,
    showHead: Boolean = true
) {
    Yüzey(
        değiştirici = değiştirici,
        şekil = YuvarlakKöşeŞekli(32dp),
        renk = eğer (arka plan varsa) MaterialTheme.colorScheme.surface.copy(alpha = backgroundTransparency)
                aksi takdirde MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.2f),
        tonalElevation = 0.dp,
    ) {
        Sütun(
            değiştirici = (if (showHead) Modifier.fillMaxSize() else Modifier.fillMaxWidth())
                .padding(16dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            eğer (showHead) {
                Sütun(
                    değiştirici = Değiştirici.ağırlık(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Kutu(
