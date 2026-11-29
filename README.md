# KingMC AutoBuy Totem (Meteor Addon - Minecraft 1.21.11)

## Cách build ra file `.jar`
1. Giải nén file `.zip` và mở terminal tại thư mục `kingmc-autobuy-totem-1.21.11`.
2. Cài sẵn **Java 21** và **Gradle** (hoặc tạo wrapper: `gradle wrapper --gradle-version 8.12`).
3. Chạy lệnh `./gradlew build` (hoặc `gradlew.bat build` trên Windows).
   *(Lưu ý: Nếu Gradle báo không tìm thấy bản `yarn` hoặc `meteor` tương ứng với `1.21.11`, chỉ cần cập nhật đúng tag build trong `gradle.properties` và `gradle/libs.versions.toml`).*
4. Lấy file `kingmc-autobuy-totem-1.0.0.jar` trong `build/libs/` và chép vào thư mục `mods` cùng Meteor Client.
