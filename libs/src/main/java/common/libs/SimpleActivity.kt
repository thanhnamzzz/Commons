package common.libs

import android.content.pm.ActivityInfo
import android.content.res.Configuration
import android.graphics.Point
import android.os.Bundle
import android.view.LayoutInflater
import androidx.appcompat.app.AppCompatActivity
import androidx.viewbinding.ViewBinding
import common.libs.extensions.isR30Plus
import common.libs.extensions.viewBinding
import kotlin.math.min

/**
 * Activity cơ sở có sẵn ViewBinding ([binding]) và khoá hướng màn hình **chỉ trên điện thoại**.
 *
 * Màn hình rộng ([isLargeScreen]: tablet, foldable đang mở) thì để xoay / tràn tự do, tránh letterbox
 * (chuẩn Tier 3 adaptive của Google Play).
 *
 * Cách dùng: activity con override [phoneOrientation], VD PORTRAIT cho màn danh sách, LANDSCAPE cho màn
 * game / piano. Activity đó:
 * - KHÔNG khai báo `android:screenOrientation` trong manifest (nếu có, giá trị manifest áp dụng cả trên màn rộng).
 * - Nên khai báo `android:configChanges="orientation|screenSize|smallestScreenSize|screenLayout"` để không bị
 *   tạo lại khi xoay / gập/mở máy. Có thể thêm `keyboard|keyboardHidden|navigation` để không bị tạo lại khi
 *   cắm bàn phím vật lý (tablet, ChromeOS); không bắt buộc.
 *
 * Khoá được xét ở [onCreate] và xét lại ở mỗi [onConfigurationChanged] (từ 4.8): activity khai báo
 * configChanges không bị tạo lại khi gập / mở foldable, nên mở app ở màn ngoài (bị khoá) rồi mở máy ra thì
 * khoá được bỏ, hết letterbox; gập lại thì khoá lại. Activity con override [onConfigurationChanged] phải gọi
 * `super.onConfigurationChanged(newConfig)`.
 *
 * @property phoneOrientation Hướng khoá trên điện thoại (`ActivityInfo.SCREEN_ORIENTATION_*`).
 *   UNSPECIFIED (mặc định) = không khoá ở đâu cả, activity không bị đụng tới.
 * @property largeScreenMinDp Ngưỡng smallest width (dp) coi là màn hình rộng. 600dp = mốc tablet / foldable
 *   mở của Android.
 * @property isLargeScreen true nếu màn hình đang dùng là tablet / foldable đang mở (smallest width >=
 *   [largeScreenMinDp]). Đo theo cửa sổ lớn nhất mà màn hình cho phép (từ 4.8), KHÔNG theo
 *   `resources.configuration`: khi activity đang bị letterbox, configuration co lại bằng vùng letterbox nên sẽ
 *   luôn tưởng là điện thoại và giữ khoá mãi. Chia đôi màn hình trên tablet vẫn tính là màn rộng (không khoá
 *   trong cửa sổ nhỏ).
 */
abstract class SimpleActivity<VB : ViewBinding>(bindingInflater: (LayoutInflater) -> VB) :
    AppCompatActivity() {
    protected val binding by viewBinding(bindingInflater)

    protected open val phoneOrientation: Int = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED

    protected open val largeScreenMinDp: Int = LARGE_SCREEN_MIN_DP

    protected val isLargeScreen: Boolean
        get() = displaySmallestWidthDp() >= largeScreenMinDp

    override fun onCreate(savedInstanceState: Bundle?) {
        applyPhoneOrientation()
        super.onCreate(savedInstanceState)
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        super.onConfigurationChanged(newConfig)
        applyPhoneOrientation()
    }

    private fun applyPhoneOrientation() {
        if (phoneOrientation == ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED) return
        val wanted = if (isLargeScreen) ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED else phoneOrientation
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
