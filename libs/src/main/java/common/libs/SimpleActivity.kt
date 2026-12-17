package common.libs

import android.content.pm.ActivityInfo
import android.os.Bundle
import android.view.LayoutInflater
import androidx.appcompat.app.AppCompatActivity
import androidx.viewbinding.ViewBinding
import common.libs.extensions.viewBinding

abstract class SimpleActivity<VB : ViewBinding>(bindingInflater: (LayoutInflater) -> VB) :
    AppCompatActivity() {
    protected val binding by viewBinding(bindingInflater)

    /**
     * Hướng khoá trên ĐIỆN THOẠI (ActivityInfo.SCREEN_ORIENTATION_*), VD PORTRAIT cho màn danh sách,
     * LANDSCAPE cho màn game/piano. Màn hình rộng ([isLargeScreen]: tablet, foldable mở) thì
     * để xoay/tràn tự do, tránh letterbox (chuẩn Tier 3 adaptive của Google Play).
     *
     * UNSPECIFIED (mặc định) = không khoá ở đâu cả.
     * Activity dùng cờ này KHÔNG khai báo screenOrientation trong manifest, và nên khai báo
     * configChanges="orientation|screenSize|smallestScreenSize|screenLayout" để không bị tạo lại khi xoay.
     */
    protected open val phoneOrientation: Int = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED

    /** Ngưỡng smallest width (dp) coi là màn hình rộng. 600dp = mốc tablet / foldable mở của Android. */
    protected open val largeScreenMinDp: Int = LARGE_SCREEN_MIN_DP

    /** true nếu thiết bị là tablet / foldable đang mở (smallest width >= [largeScreenMinDp]). */
    protected val isLargeScreen: Boolean
        get() = resources.configuration.smallestScreenWidthDp >= largeScreenMinDp

    override fun onCreate(savedInstanceState: Bundle?) {
        if (phoneOrientation != ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED && !isLargeScreen) {
            requestedOrientation = phoneOrientation
        }
        super.onCreate(savedInstanceState)
    }

    companion object {
        const val LARGE_SCREEN_MIN_DP = 600
    }
}
