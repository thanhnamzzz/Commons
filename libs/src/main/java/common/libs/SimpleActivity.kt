package common.libs

import android.content.pm.ActivityInfo
import android.content.res.Configuration
import android.graphics.Point
import android.os.Bundle
import android.view.LayoutInflater
import androidx.annotation.ColorInt
import androidx.appcompat.app.AppCompatActivity
import androidx.viewbinding.ViewBinding
import common.libs.extensions.SimpleSystemBars
import common.libs.extensions.applySimpleSystemBars
import common.libs.extensions.applyTransparentSystemBars
import common.libs.extensions.getBackgroundColor
import common.libs.extensions.isR30Plus
import common.libs.extensions.viewBinding
import kotlin.math.min

/**
 * Activity cơ sở: có sẵn ViewBinding, khoá hướng màn hình chỉ trên điện thoại, và cài đặt system bar.
 *
 * **Override ở activity con khi cần khác mặc định** (không bắt buộc):
 * - [simpleOrientation]: hướng khoá trên điện thoại. Mặc định không khoá.
 * - [simpleLargeScreenDp]: ngưỡng coi là màn hình rộng. Mặc định 600dp, hiếm khi cần đổi.
 * - [simpleTransparentBars]: system bar trong suốt, chữ tự tương phản với nền. Mặc định bật.
 * - [simpleBarsColor]: màu nền dưới system bar. Mặc định tự đọc.
 * - [simpleSystemBars]: ẩn / hiện system bar. Mặc định không đụng tới.
 *
 * **Chỉ đọc, không override:** [binding], [isSimpleLargeScreen].
 *
 * **Activity con vẫn phải tự làm:** gọi `setContentView(binding.root)` và thêm padding theo WindowInsets.
 */
abstract class SimpleActivity<VB : ViewBinding>(bindingInflater: (LayoutInflater) -> VB) :
    AppCompatActivity() {
    protected val binding by viewBinding(bindingInflater)

    /**
     * Hướng khoá trên điện thoại (`ActivityInfo.SCREEN_ORIENTATION_*`). Màn rộng luôn được xoay tự do.
     *
     * Không khai báo `android:screenOrientation` trong manifest. Nên khai báo
     * `configChanges="orientation|screenSize|smallestScreenSize|screenLayout"`. Nếu override [onConfigurationChanged]
     * thì phải gọi super.
     */
    protected open val simpleOrientation: Int = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED

    /**
     * Smallest width (dp) từ mức này trở lên là màn hình rộng (tablet, foldable đang mở).
     */
    protected open val simpleLargeScreenDp: Int = LARGE_SCREEN_MIN_DP

    /**
     * System bar trong suốt, chữ / icon tương phản với [simpleBarsColor]. Khi bật, không gọi `enableEdgeToEdge` nữa.
     */
    protected open val simpleTransparentBars: Boolean = true

    /**
     * Màu nền dưới system bar, đọc từ layout gốc rồi đến theme. Chỉ override khi phía trên màn hình là ảnh, gradient
     * hoặc header khác màu nền. Không có tác dụng khi [simpleTransparentBars] = false.
     */
    @ColorInt
    protected open fun simpleBarsColor(): Int = binding.root.getBackgroundColor()

    /**
     * Ẩn / hiện system bar lúc mở màn. Muốn đổi lúc màn đang chạy thì gọi [applySimpleSystemBars]:
     * ```
     * window.applySimpleSystemBars(SimpleSystemBars.SHOW_ALL)        // hiện lại cả hai
     * window.applySimpleSystemBars(SimpleSystemBars.HIDE_NAVIGATION) // chỉ hiện status bar
     * window.applySimpleSystemBars(SimpleSystemBars.HIDE_STATUS)     // chỉ hiện navigation bar
     * window.applySimpleSystemBars(SimpleSystemBars.HIDE_ALL)        // ẩn cả hai
     * ```
     * UNSPECIFIED không hiện lại thanh đang ẩn. Activity bị tạo lại thì quay về giá trị khai báo ở đây.
     */
    protected open val simpleSystemBars: SimpleSystemBars = SimpleSystemBars.UNSPECIFIED

    /**
     * true nếu là màn hình rộng. Đo theo màn hình, không theo cửa sổ, nên vẫn đúng khi bị letterbox hoặc chia đôi.
     */
    protected val isSimpleLargeScreen: Boolean
        get() = displaySmallestWidthDp() >= simpleLargeScreenDp

    override fun onCreate(savedInstanceState: Bundle?) {
        applyPhoneOrientation()
        super.onCreate(savedInstanceState)
        if (simpleTransparentBars) applyTransparentSystemBars(simpleBarsColor())
        window.applySimpleSystemBars(simpleSystemBars)
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        applyPhoneOrientation()
    }

    private fun applyPhoneOrientation() {
        if (simpleOrientation == ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED) return
        val wanted = if (isSimpleLargeScreen) ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED else simpleOrientation
        if (requestedOrientation != wanted) requestedOrientation = wanted
    }

    private fun displaySmallestWidthDp(): Float {
        val widthPx: Int
        val heightPx: Int
        if (isR30Plus()) {
            val bounds = windowManager.maximumWindowMetrics.bounds
            widthPx = bounds.width()
            heightPx = bounds.height()
        } else {
            val size = Point()
            @Suppress("DEPRECATION")
            windowManager.defaultDisplay.getRealSize(size)
            widthPx = size.x
            heightPx = size.y
        }
        return min(widthPx, heightPx) / resources.displayMetrics.density
    }

    companion object {
        const val LARGE_SCREEN_MIN_DP = 600
    }
}
