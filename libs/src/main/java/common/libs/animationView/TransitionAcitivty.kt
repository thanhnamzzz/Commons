package common.libs.animationView

import android.app.Activity
import android.os.Bundle
import android.view.View
import androidx.core.app.ActivityOptionsCompat

/**
 * Hiệu ứng chuyển cảnh chia sẻ View giữa 2 Activity (Shared Element Transition).
 * 
 * Lưu ý: Ở Activity thứ 2, cần thêm thuộc tính `android:transitionName="sharedElementName"` 
 * vào View đích muốn áp dụng hiệu ứng chuyển động.
 *
 * @param viewTarget View nguồn ở Activity hiện tại bắt đầu chuyển cảnh.
 * @param sharedElementName Tên định danh chung (transitionName) liên kết giữa 2 View ở 2 Activity.
 * @return [Bundle] chứa thông tin hiệu ứng để truyền vào `startActivity(intent, bundle)`.
 */
fun Activity.activityMakeSceneTransition(
	viewTarget: View,
	sharedElementName: String
): Bundle? {
	return ActivityOptionsCompat.makeSceneTransitionAnimation(
		this,
		viewTarget,
		sharedElementName
	).toBundle()
}

/**
 * Hiệu ứng cắt và mở rộng (Clip Reveal Animation).
 * Activity mới sẽ mở ra theo dạng cắt và mở dần từ vị trí tọa độ của [viewTarget].
 *
 * @param viewTarget View nguồn làm mốc xác định kích thước và vị trí mở hiệu ứng.
 * @param startX Tọa độ X tương đối trên View bắt đầu hiệu ứng (mặc định là 0).
 * @param startY Tọa độ Y tương đối trên View bắt đầu hiệu ứng (mặc định là 0).
 * @return [Bundle] chứa thông tin hiệu ứng để truyền vào `startActivity(intent, bundle)`.
 */
fun activityMakeClipRevealAnimation(
	viewTarget: View,
	startX: Int = 0,
	startY: Int = 0
): Bundle? {
	return ActivityOptionsCompat.makeClipRevealAnimation(
		viewTarget, startX, startY,
		viewTarget.width, viewTarget.height
	).toBundle()
}

/**
 * Hiệu ứng phóng to (Scale Up Animation).
 * Activity mới sẽ phóng to dần từ vị trí và kích thước của [viewTarget].
 *
 * @param viewTarget View nguồn làm mốc bắt đầu phóng to.
 * @param startX Tọa độ X tương đối trên View bắt đầu phóng to (mặc định là 0).
 * @param startY Tọa độ Y tương đối trên View bắt đầu phóng to (mặc định là 0).
 * @return [Bundle] chứa thông tin hiệu ứng để truyền vào `startActivity(intent, bundle)`.
 */
fun activityMakeScaleUpAnimation(
	viewTarget: View,
	startX: Int = 0,
	startY: Int = 0
): Bundle? {
	return ActivityOptionsCompat.makeScaleUpAnimation(
		viewTarget, startX, startY,
		viewTarget.width, viewTarget.height
	).toBundle()
}

/**
 * Hiệu ứng chuyển Activity tùy chỉnh bằng file tài nguyên XML animation.
 *
 * @param enterRes Id tài nguyên animation cho Activity mở ra (Enter animation).
 * @param exitRes Id tài nguyên animation cho Activity hiện tại đóng lại (Exit animation).
 * @return [Bundle] chứa thông tin hiệu ứng để truyền vào `startActivity(intent, bundle)`.
 */
fun Activity.activityMakeCustomAnimation(enterRes: Int, exitRes: Int): Bundle? {
	return ActivityOptionsCompat.makeCustomAnimation(this, enterRes, exitRes).toBundle()
}

/**
 * Hiệu ứng cơ bản mặc định của hệ thống khi chuyển Activity.
 *
 * @return [Bundle] chứa cấu hình cơ bản để truyền vào `startActivity(intent, bundle)`.
 */
fun activityMakeBasicAnimation(): Bundle? {
	return ActivityOptionsCompat.makeBasic().toBundle()
}

/**
 * Chuyển Activity tức thì mà không có bất kỳ hiệu ứng chuyển động nào (No Animation).
 *
 * @return [Bundle] để truyền vào `startActivity(intent, bundle)`.
 */
fun Activity.activityMakeNoAnimation(): Bundle? {
	return ActivityOptionsCompat.makeCustomAnimation(this, 0, 0).toBundle()
}