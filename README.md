[![](https://jitpack.io/v/thanhnamzzz/Commons.svg)](https://jitpack.io/#thanhnamzzz/Commons)

# Download
#### Gradle:

```gradle
repositories {
  mavenCentral()
  maven { url 'https://jitpack.io' }
}

dependencies {
  implementation 'com.github.thanhnamzzz:Commons:last-version'
}
```


##
#### BaseApp:
| Class | Description |
| --- | --- |
| `SimpleActivity` | A simple class is integrated with viewbinding for activity. Hỗ trợ khoá hướng màn hình chỉ trên điện thoại (xem [Adaptive screen orientation](#adaptive-screen-orientation-47-48)) và cài đặt system bar (xem [System bars](#system-bars-49)). Nâng cấp từ bản cũ: xem [Thay đổi 4.9](#thay-đổi-49) |
| `SimpleFragment` | A simple class is integrated with viewbinding for fragment |
#### CustomView:
| View | Description |
| --- | --- |
| `FingerGestures` | Touch and swipe for a view |
| `GradientBackgroundButton` | Gradient background button |
| `GradientTextView` | Gradient text view |
| `StrokeTextView` | Stroke text view |
| `ProgressWheel` | A custom progressbar |
| `Material Edittext` | A custom Edittext with label, color, font |
#### Extensions:
Many extensions such as:
- `Binding`: for class `SimpleActivity` và `SimpleFragment`
- `Bitmap`:
  + `saveBitmapToJpgCache`
  + `saveBitmapToPng`
  + `bitmapResize`
  + `cropWithRect`
- `File`: Function for File(), storage,
- `TextTime`: format text time
- `VersionSDK`: function check version SDK
- `View`: `VISIBLE`, `GONE`, `INVISIBLE`, view's point location (in screen)
- `Window`:
  + `updateStatusBarColors`, `updateStatusBarForegroundColor`, `updateNavigationBarColors`, `updateNavigationBarForegroundColor`: deprecated từ 4.9, dùng `applyTransparentSystemBars`
- `SystemBars`:
  + `applyTransparentSystemBars`: status bar và navigation bar trong suốt, chữ đen / trắng tự tương phản với nền. Gọi sau `setContentView`, thay cho `enableEdgeToEdge`
  + `applySimpleSystemBars`: ẩn / hiện status bar và navigation bar, gọi được lúc màn đang chạy
#### Global Functions:
- `ClipboardFunction`: `copyToClipboard` and `getTextFromClipboard`
- `FileUtils`: check hidden directory, mineType of file, copy file, date file, size file, Video Resolution, Image Resolution
- `GlobalFunction`:
  + `hideSystemNavigationBar`
  + `hideSystemStatusBar`
  + `hideSystemUiBar` (both navigation and status bar)
  + `showSystemUiBar`
  + `hideKeyBoard` and `showKeyBoard`
  + `shareApp`: share link app
  + `shareFile`
  + `shareText`
  + `openMarket`
- `Permission Setting`: Open the app's permission settings.
- `Sort`: Sort the data list in ascending order (***isAscending = true***) or descending order (***isAscending = false***) based on the reference (***propertySelector***) of the data list.
#### Views:
- `ImageGlide`: methods for loading images with Glide.
- `MyToast`: a custom layout for Toast.
- `ThemeApp`: functions for setting the app theme (night mode, light mode)

## System bars (4.9)
### System bar trong suốt
`SimpleActivity` tự làm status bar và navigation bar trong suốt, chữ đen / trắng tương phản với nền màn hình.
Mặc định bật cho mọi activity kế thừa.

```kotlin
class HomeActivity : SimpleActivity<ActivityHomeBinding>(ActivityHomeBinding::inflate) {
    // Tuỳ chọn: chỉ cần khi phía trên màn hình là ảnh hoặc header khác màu nền
    override fun simpleBarsColor() = Color.BLACK
}

class OldActivity : SimpleActivity<ActivityOldBinding>(ActivityOldBinding::inflate) {
    // Tắt: SimpleActivity không đụng tới system bar
    override val simpleTransparentBars = false
}
```
- Khi bật (mặc định), không gọi `enableEdgeToEdge` ở activity con nữa, vì lần gọi sau sẽ ghi đè.
- Activity con vẫn phải tự thêm padding theo `WindowInsets`.
- Màu nền tự đọc từ `android:background` của layout gốc, sau đó đến `windowBackground` của theme.
- Activity không kế thừa `SimpleActivity` thì gọi `applyTransparentSystemBars()` sau `setContentView`.

### Ẩn / hiện system bar
```kotlin
class GameActivity : SimpleActivity<ActivityGameBinding>(ActivityGameBinding::inflate) {
    override val simpleSystemBars = SimpleSystemBars.HIDE_ALL
}
```

| Giá trị | Status bar | Navigation bar |
| --- | --- | --- |
| `UNSPECIFIED` (mặc định) | Không đụng tới | Không đụng tới |
| `SHOW_ALL` | Hiện | Hiện |
| `HIDE_NAVIGATION` | Hiện | Ẩn |
| `HIDE_STATUS` | Ẩn | Hiện |
| `HIDE_ALL` | Ẩn | Ẩn |

Đổi lúc màn đang chạy, VD khi vào / thoát chế độ toàn màn hình:
```kotlin
window.applySimpleSystemBars(SimpleSystemBars.HIDE_ALL) // ẩn cả hai
window.applySimpleSystemBars(SimpleSystemBars.SHOW_ALL) // hiện lại cả hai
```
- Mỗi giá trị (trừ `UNSPECIFIED`) đặt trạng thái cho **cả hai** thanh. Chỉ muốn hiện status bar thì dùng `HIDE_NAVIGATION`.
- `UNSPECIFIED` không hiện lại thanh đang ẩn, phải dùng `SHOW_ALL`.
- Activity bị tạo lại thì quay về giá trị khai báo ở `simpleSystemBars`.
- Thanh đang ẩn chỉ hiện tạm khi người dùng vuốt từ mép màn hình.

### Thay đổi 4.9
**Mới:** `simpleTransparentBars`, `simpleBarsColor()`, `simpleSystemBars` trong `SimpleActivity`; extension
`applyTransparentSystemBars` và `applySimpleSystemBars`.

**Không tương thích ngược.** Đổi tên trong `SimpleActivity`:

| Trước 4.9 | Từ 4.9 |
| --- | --- |
| `phoneOrientation` | `simpleOrientation` |
| `largeScreenMinDp` | `simpleLargeScreenDp` |
| `isLargeScreen` | `isSimpleLargeScreen` |

**Các bước nâng cấp từ 4.8 trở xuống:**
1. Đổi tên các thuộc tính theo bảng trên. Chỗ nào còn override tên cũ sẽ bị lỗi biên dịch.
2. Xoá `enableEdgeToEdge()` ở activity kế thừa `SimpleActivity`, nếu không nó sẽ ghi đè cài đặt mới.
3. Kiểm tra từng màn đã thêm padding theo `WindowInsets` chưa. System bar trong suốt được bật mặc định nên nội dung tràn
   xuống dưới các thanh. Màn chưa sẵn sàng thì override `simpleTransparentBars = false`.
4. Thay các hàm `updateStatusBar...` / `updateNavigationBar...` bằng `simpleTransparentBars` hoặc
   `applyTransparentSystemBars`. Hàm cũ vẫn chạy nhưng đã deprecated.

## Adaptive screen orientation (4.7, 4.8)
`SimpleActivity` có thể khoá hướng màn hình **chỉ trên điện thoại**. Trên màn hình rộng (tablet, foldable đang mở:
smallest width >= 600dp) activity được để xoay tự do và tràn hết màn hình, không bị letterbox (đóng khung như điện thoại)
theo chuẩn [Google Play adaptive quality – Tier 3](https://developer.android.com/blog/posts/google-play-adaptive-quality-standards).
Khoá được xét lại mỗi khi màn hình đổi (gập / mở foldable), không chỉ lúc mở activity.

```kotlin
class HomeActivity : SimpleActivity<ActivityHomeBinding>(ActivityHomeBinding::inflate) {
    // Điện thoại: khoá dọc. Tablet / foldable: xoay tự do
    override val simpleOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
}

class PianoActivity : SimpleActivity<ActivityPianoBinding>(ActivityPianoBinding::inflate) {
    // Điện thoại: khoá ngang. Tablet / foldable: xoay tự do
    override val simpleOrientation = ActivityInfo.SCREEN_ORIENTATION_LANDSCAPE
}
```

| Thuộc tính | Mô tả |
| --- | --- |
| `simpleOrientation` | Hướng khoá trên điện thoại (`ActivityInfo.SCREEN_ORIENTATION_*`). Mặc định `UNSPECIFIED` = không khoá ở đâu cả (giống hành vi trước bản 4.7) |
| `simpleLargeScreenDp` | Ngưỡng smallest width (dp) được coi là màn hình rộng. Mặc định `600` |
| `isSimpleLargeScreen` | `true` khi màn hình đang dùng là tablet / foldable đang mở. Đo theo kích thước màn hình (cửa sổ lớn nhất màn hình cho phép), không theo cửa sổ hiện tại |

Khai báo trong `AndroidManifest.xml`:
```xml
<activity
    android:name=".HomeActivity"
    android:configChanges="orientation|screenSize|smallestScreenSize|screenLayout" />
```
- Bỏ `android:screenOrientation` của activity, nếu không giá trị trong manifest vẫn áp dụng cả trên màn hình rộng.
- `configChanges` cần đủ 4 giá trị trên để activity không bị tạo lại khi xoay, chia đôi màn hình, gập / mở foldable:

| Giá trị | Khi nào đổi |
| --- | --- |
| `orientation` | Xoay dọc / ngang |
| `screenSize` | Kích thước cửa sổ đổi (xoay, chia đôi màn hình, kéo cửa sổ) |
| `smallestScreenSize` | Gập / mở foldable, kéo dãn cửa sổ trên tablet |
| `screenLayout` | Nhóm kích thước / tỉ lệ màn hình đổi (thường đi kèm khi gập / mở) |

- Tuỳ chọn: thêm `keyboard|keyboardHidden|navigation` để activity không bị tạo lại khi cắm / rút **bàn phím vật lý**
  hoặc đổi thiết bị điều hướng (tablet, ChromeOS). Chỉ an toàn khi app không có resource theo bàn phím / điều hướng
  (`values-keysexposed`, `-nokeys`, `-dpad`…).
- Activity con override `onConfigurationChanged` thì phải gọi `super.onConfigurationChanged(newConfig)`, nếu không khoá
  sẽ không được xét lại.

Tên thuộc tính trong hai mục dưới là tên của bản đó, từ 4.9 đã đổi (xem [Thay đổi 4.9](#thay-đổi-49)).

### Thay đổi 4.8
- **Sửa lỗi letterbox trên foldable:** mở app ở màn ngoài (bị khoá, VD dọc) rồi mở máy ra thì activity vẫn bị khoá và bị
  letterbox, vì activity khai báo `configChanges` không bị tạo lại và khoá chỉ được xét trong `onCreate`. Từ 4.8 khoá được
  xét lại trong `onConfigurationChanged`: mở máy ra thì bỏ khoá, gập lại thì khoá lại.
- **`isLargeScreen` đo theo màn hình:** trước 4.8 đo theo `resources.configuration.smallestScreenWidthDp`. Khi activity
  đang bị letterbox, configuration co lại bằng vùng letterbox nên luôn tưởng là điện thoại. Từ 4.8 đo theo cửa sổ lớn nhất
  của màn hình (`WindowManager.maximumWindowMetrics`, Android 11+; Android 10 trở xuống dùng `Display.getRealSize`).
  Hệ quả: chia đôi màn hình trên tablet vẫn tính là màn rộng (không khoá trong cửa sổ nhỏ).

### Thay đổi 4.7
- Thêm `phoneOrientation`, `largeScreenMinDp`, `isLargeScreen`.
- Thay đổi không tương thích ngược: activity con nào đã tự khai báo thuộc tính tên `phoneOrientation`, `largeScreenMinDp` hoặc `isLargeScreen` thì phải xoá đi (hoặc thêm `override`).

## AnimationView
### Kotlin
#### Import render animations

```kotlin
import io.virgo_common.common_libs.animationView.AnimationView
```

#### Start animation

```kotlin
// Declare TextView
val textView: TextView = findViewById(R.id.TextView)

// Create Render Class
 val animationView = AnimationView()

// Set Animation
animationView.setAnimation(Bounce().InDown(textView))
animationView.setDuration(2000L)
animationView.isLoop(true) //or false
animationView.setDelayLoop(1000L)
animationView.start()
```

## Animations

To animate the view, add the class name and specific animation method name`setAnimation` to an view. You can include the method `setDuration` to specify duration of animation. Default value for `duration` is `1000 Milliseconds`. Next, you need to add one of the following classes to the view:

| Class Name  |             |             |             |             |             |		  |
| ----------- | ----------- | ----------- | ----------- | ----------- | ----------- | ----------- |
| `Attention` | `Bounce`    | `Fade`      | `Flip   `   | `Rotate`    | `Slide`     | `Zoom`      |

Next, you can choose whether to loop the animation (by default, it’s disabled) using the `isLoop` method, and set the delay before the next animation using the `setDelayLoop` method (default is 1 second).

### Attention

| `Attention`       |                    |  		      |                    |
| ----------------- | ------------------ | ------------------ | ------------------ |
| `Bounce`|<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/1-attention-bounce.c6335f3d.gif">| `Flash`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/2-attention-flash.27fb56e5.gif">|
| `Pulse`           |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/3-attention-pulse.ee6d1fae.gif">| `Ruberband`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/4-attention-ruberband.a701fa5b.gif">|
| `Shake`           |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/5-attention-shake.62d9243a.gif">| `Standup`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/6-attention-standup.553e1945.gif">|
| `Swing`           |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/7-attention-swing.602dd7aa.gif">| `Tada`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/8-attention-tada.faa9f3c1.gif">|
| `Wave`            |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/9-attention-wave.9a37979d.gif">| `Wobble`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/10-attention-wobble.42ac8c56.gif">|

### Bounce

| `Bounce`	    |                    |       	      |                    |
| ----------------- | ------------------ | ------------------ | ------------------ |
| `InDown`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/15-bounce-in-down.6aad1cbd.gif">| `InUp`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/13-bounce-in-up.7a1d7c17.gif">|
| `InLeft`           |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/11-bounce-in-left.ebc9bc0f.gif">| `InRight`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/12-bounce-in-right.a66d3b31.gif">|
| `In`           |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/14-bounce-in.2ef584a6.gif">	|		|		|

### Fade

| `Fade`            |                    |                    |                    |
| ----------------- | ------------------ | ------------------ | ------------------ |
| `InDown`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/18-fade-in-down.24e645e6.gif">| `InUp`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/19-fade-in-up.a2b79fa7.gif">|
| `InLeft`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/16-fade-in-left.6e93da17.gif">| `InRight`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/17-fade-in-right.59345f8c.gif">|
| `OutDown`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/22-fade-out-down.4f4ebc27.gif">| `OutUp`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/25-fade-out-up.75f60e2d.gif">|
| `OutLeft`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/20-fade-out-left.7f1583e0.gif">| `OutRight`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/21-fade-out-right.ff6adf09.gif">|
| `In`               |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/23-fade-in.532822b1.gif">| `Out`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/24-fade-out.a3ee0d3a.gif">|

### Flip

| `Flip`            |                    |                    |                    |
| ----------------- | ------------------ | ------------------ | ------------------ |
| `InX`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/26-flip-in-x.1de9f264.gif">| `InY`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/27-flip-in-y.8f45c5e1.gif">|
| `OutX`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/28-flip-out-x.09be8ac3.gif">| `OutY`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/29-flip-out-y.f5c532a8.gif">|

### Rotate

| `Rotate`          |                    |                    |                    |
| ----------------- | ------------------ | ------------------ | ------------------ |
| `InDownLeft`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/30-rotate-in-down-left.cdd124aa.gif">| `InDownRight`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/31-rotate-in-down-right.f0693f8b.gif">|
| `InUpLeft`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/32-rotate-in-up-left.f818146d.gif">| `InUpRight`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/33-rotate-in-up-right.537606e2.gif">|
| `OutDownLeft`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/34-rotate-out-down-left.de06d895.gif">| `OutDownRight`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/35-rotate-out-down-right.f4505ac5.gif">|
| `OutUpLeft`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/39-rotate-up-left.de13c028.gif">| `OutUpRight`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/36-rotate-out-up-right.ddb7df75.gif">|
| `In`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/37-rotate-in.08924c36.gif">| `Out`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/38-rotate-out.b127d7a8.gif">|

### Slide

| `Slide`           |                    |                    |                    |
| ----------------- | ------------------ | ------------------ | ------------------ |
| `InDown`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/40-slide-in-down.efa18709.gif">| `InUp`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/43-slide-in-up.0f918432.gif">|
| `InLeft`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/41-slide-in-left.da5a9127.gif">| `InRight`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/42-slide-in-right.f0e33c31.gif">|
| `OutDown`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/44-slide-out-down.269616ff.gif">| `OutUp`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/47-slide-out-up.7efa439e.gif">|
| `OutLeft`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/45-slide-out-left.4226eca7.gif">| `OutRight`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/46-slide-out-right.f283b64b.gif">|

### Zoom

| `Zoom`            |                    |                    |                    |
| ----------------- | ------------------ | ------------------ | ------------------ |
| `InDown`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/48-zoom-in-down.6e41a799.gif">| `InUp`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/51-zoom-in-up.40e3a26e.gif">|
| `InLeft`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/49-zoom-in-left.82604bb4.gif">| `InRight`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/50-zoom-in-right.a419ab92.gif">|
| `OutDown`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/52-zoom-out-down.cb3ee254.gif">| `OutUp`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/57-zoom-out-up.0c74d038.gif">|
| `OutLeft`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/53-zoom-out-left.79cb419d.gif">| `OutRight`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/54-zoom-out-right.7a3ac74d.gif">|
| `In`          |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/55-zoom-in.1c0c5d5a.gif">| `Out`              |<img width="200" alt="portfolio_view" src="https://gayanvoice.github.io/android-animations/static/media/56-zoom-out.f0c52b21.gif">|

This android view animations library supports number of animations. This effect is inspired by the following library:
Click here https://github.com/gayanvoice/android-animations-kotlin

#### Rebuild from [`CommonLib`](https://github.com/thanhnamzzz/CommonLib)
