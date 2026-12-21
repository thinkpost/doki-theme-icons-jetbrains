package io.unthrottled.doki.icons.jetbrains.onboarding

import com.intellij.notification.Notification
import com.intellij.notification.NotificationGroupManager
import com.intellij.notification.NotificationListener
import com.intellij.notification.NotificationType
import com.intellij.notification.impl.NotificationsManagerImpl
import com.intellij.openapi.project.Project
import com.intellij.openapi.ui.popup.Balloon
import com.intellij.openapi.util.Disposer
import com.intellij.ui.BalloonLayoutData
import icons.DokiThemeIconz.PLUGIN_ICON
import io.unthrottled.doki.icons.jetbrains.Constants.PLUGIN_NAME
import io.unthrottled.doki.icons.jetbrains.tools.BalloonTools.fetchBalloonParameters
import org.intellij.lang.annotations.Language
import java.awt.Rectangle
import javax.swing.RootPaneContainer
import javax.swing.SwingUtilities

@Suppress("MaxLineLength")
@Language("HTML")
private fun buildUpdateMessage(): String =
  """
  What's New?<br>
  <ul>
    <li>New UI tool window stripe icons are themed again.</li>
    <li>Third-party plugin icons (Qoder, CodeBuddy, Kilo Code, Air, ...) keep their shape and are tinted with the theme accent color.</li>
    <li>Fixed the settings Apply button staying disabled after the first apply.</li>
  </ul>
  更新内容<br>
  <ul>
    <li>新 UI 工具窗口条纹图标恢复主题化。</li>
    <li>第三方插件图标（Qoder、CodeBuddy、Kilo Code、Air 等）保留原始形状，改为渲染主题强调色。</li>
    <li>修复设置页「应用」按钮首次点击后失效的问题。</li>
  </ul>
  更新內容<br>
  <ul>
    <li>新 UI 工具視窗條紋圖示恢復主題化。</li>
    <li>第三方外掛圖示（Qoder、CodeBuddy、Kilo Code、Air 等）保留原始形狀，改為渲染主題強調色。</li>
    <li>修復設定頁「套用」按鈕首次點擊後失效的問題。</li>
  </ul>
  <br>See the <a href="https://github.com/doki-theme/doki-theme-icons-jetbrains#documentation">documentation</a> for features, usages, and configurations.
  <br>The <a href="https://github.com/doki-theme/doki-theme-icons-jetbrains/blob/master/CHANGELOG.md">changelog</a> is available for more details.
  <br><br>
  Thanks for downloading! / 感谢下载！/ 感謝下載！
  </div>
  """.trimIndent()

object UpdateNotification {
  private const val UPDATE_CHANNEL_NAME = "$PLUGIN_NAME Updates"
  private val notificationGroup =
    NotificationGroupManager.getInstance()
      .getNotificationGroup(UPDATE_CHANNEL_NAME)

  fun display(
    project: Project,
    newVersion: String,
  ) {
    val updateNotification =
      notificationGroup.createNotification(
        buildUpdateMessage(),
        NotificationType.INFORMATION,
      )
        .setTitle("$PLUGIN_NAME updated to v$newVersion")
        .setIcon(PLUGIN_ICON)
        .setListener(NotificationListener.UrlOpeningListener(false))

    showNotification(project, updateNotification)
  }

  fun sendMessage(
    title: String,
    message: String,
    project: Project? = null,
  ) {
    showRegularNotification(
      title,
      message,
      project = project,
      listener = defaultListener,
    )
  }

  private val defaultListener = NotificationListener.UrlOpeningListener(false)

  private fun showRegularNotification(
    title: String = "",
    content: String,
    project: Project? = null,
    listener: NotificationListener? = defaultListener,
  ) {
    notificationGroup.createNotification(
      content,
      NotificationType.INFORMATION,
    ).setIcon(PLUGIN_ICON)
      .setTitle(title)
      .setListener(listener ?: defaultListener)
      .notify(project)
  }

  private fun showNotification(
    project: Project,
    updateNotification: Notification,
  ) {
    try {
      val (ideFrame, notificationPosition) = fetchBalloonParameters(project)
      val balloon =
        NotificationsManagerImpl.createBalloon(
          ideFrame,
          updateNotification,
          false,
          false,
          BalloonLayoutData.fullContent(),
          Disposer.newDisposable(),
        )
      val window = SwingUtilities.getWindowAncestor(ideFrame.component)
      val layeredPane = (window as? RootPaneContainer)?.layeredPane
      if (layeredPane != null && layeredPane.width > 0 && layeredPane.height > 0) {
        val balloonSize = balloon.preferredSize
        val x = ((layeredPane.width - balloonSize.width) / 2).coerceAtLeast(0)
        val y = ((layeredPane.height - balloonSize.height) / 2).coerceAtLeast(0)
        balloon.setBounds(Rectangle(x, y, balloonSize.width, balloonSize.height))
        balloon.show(layeredPane)
      } else {
        balloon.show(notificationPosition, Balloon.Position.atLeft)
      }
    } catch (e: Throwable) {
      updateNotification.notify(project)
    }
  }
}
