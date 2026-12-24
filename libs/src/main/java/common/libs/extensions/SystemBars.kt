package common.libs.extensions

import android.app.Activity
import android.graphics.Color
import android.view.ViewGroup
import android.view.Window
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.annotation.ColorInt

/**
 * Cho nội dung tràn xuống dưới status bar và navigation bar, làm cả hai thanh trong suốt, và chọn màu chữ / icon
 * (đen hoặc trắng) tương phản với nền màn hình. Không phụ thuộc dark mode của máy.
 *
 * Đã gọi `enableEdgeToEdge` bên trong, không cần gọi lại. Activity phải tự thêm padding theo WindowInsets.
 * Gọi lại được với [backgroundColor] khác khi nền đổi lúc màn đang chạy, VD khi vuốt ViewPager.
 *
 * Không dùng `SystemBarStyle.auto` vì từ Android 10 nó cho hệ thống phủ một lớp nền mờ sau navigation bar.
 *
 * @param backgroundColor Màu nằm dưới các thanh hệ thống. Mặc định đọc [getBackgroundColor] của layout gốc, nên
 *   phải gọi sau `setContentView`; nếu gọi trước thì truyền `binding.root.getBackgroundColor()`. Tự truyền màu khi
 *   phía trên màn hình là ảnh, gradient hoặc header khác màu nền.
 */
fun ComponentActivity.applyTransparentSystemBars(
    @ColorInt backgroundColor: Int = contentBackgroundColor()
) {
    val isDarkBackground = backgroundColor.getContrastColor() == Color.WHITE
    val style = if (isDarkBackground) SystemBarStyle.dark(Color.TRANSPARENT)
    else SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
    enableEdgeToEdge(statusBarStyle = style, navigationBarStyle = style)
}

private fun Activity.contentBackgroundColor(): Int {
    val root = findViewById<ViewGroup>(android.R.id.content)?.getChildAt(0)
    return (root ?: window.decorView).getBackgroundColor()
}

/** Thanh hệ thống nào được hiện. Thanh bị ẩn sẽ hiện tạm khi người dùng vuốt từ mép màn hình. */
enum class SimpleSystemBars {
    /** Không đụng tới, giữ nguyên trạng thái của hệ thống. */
    UNSPECIFIED,

    /** Hiện cả status bar và navigation bar. */
    SHOW_ALL,

    /** Chỉ ẩn navigation bar. */
    HIDE_NAVIGATION,

    /** Chỉ ẩn status bar. */
    HIDE_STATUS,

    /** Ẩn cả hai, VD màn game / xem video. */
    HIDE_ALL
}

/** Ẩn / hiện thanh hệ thống theo [bars]. Gọi được bất cứ lúc nào, VD khi vào / thoát chế độ toàn màn hình. */
fun Window.applySimpleSystemBars(bars: SimpleSystemBars) {
    when (bars) {
        SimpleSystemBars.UNSPECIFIED -> Unit
        SimpleSystemBars.SHOW_ALL -> showSystemUiBar()
        SimpleSystemBars.HIDE_NAVIGATION -> hideSystemNavigationBar()
        SimpleSystemBars.HIDE_STATUS -> hideSystemStatusBar()
        SimpleSystemBars.HIDE_ALL -> hideSystemUiBar()
    }
}
