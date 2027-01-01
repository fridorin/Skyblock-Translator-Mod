<h1 align="center">SkyBlock Translator</h1>

<p align="center">
  <a href="https://modrinth.com/mod/skyblock-translator/versions"><img alt="Modrinth" src="https://img.shields.io/modrinth/dt/IryQN0Fj?label=Modrinth&amp;color=16a34a"></a>
  <a href="https://github.com/fridorin/Skyblock-Translator-Mod/releases/latest"><img alt="Release" src="https://img.shields.io/github/v/release/fridorin/Skyblock-Translator-Mod"></a>
  <a href="https://github.com/fridorin/Skyblock-Translator-Mod/actions/workflows/release.yml"><img alt="Build" src="https://img.shields.io/github/actions/workflow/status/fridorin/Skyblock-Translator-Mod/release.yml?branch=main&amp;label=build"></a>
  <a href="https://github.com/fridorin/Skyblock-Translator-Mod/graphs/contributors"><img alt="Contributors" src="https://img.shields.io/github/contributors/fridorin/Skyblock-Translator-Mod"></a><br>
  <a href="https://github.com/fridorin/Skyblock-Translator-Mod/issues"><img alt="Issues" src="https://img.shields.io/github/issues/fridorin/Skyblock-Translator-Mod"></a>
  <a href="https://github.com/fridorin/Skyblock-Translator-Mod/blob/main/LICENSE"><img alt="License" src="https://img.shields.io/badge/license-MIT-2563eb"></a>
  <a href="https://fabricmc.net/use/installer/"><img alt="Fabric" src="https://img.shields.io/badge/loader-Fabric-c9ad7b"></a>
</p>

<p align="center">
  <a href="README.md">English</a> · <a href="README_ru.md">Русский</a> · <a href="README_fr.md">Français</a> · <a href="README_vi.md">Tiếng Việt</a>
</p>

SkyBlock Translator là mod Fabric phía máy khách dành cho Hypixel SkyBlock. Bạn có thể đọc hội thoại nhiệm vụ, so sánh chỉ số vật phẩm và theo dõi tin nhắn nhóm bằng tiếng Việt. Giữ tên tiếng Anh để tìm trên sàn đấu giá và chỉ dịch mô tả nếu muốn. Không cần cài trên máy chủ.

**[Tải mod · Modrinth](https://modrinth.com/mod/skyblock-translator/versions)** · [GitHub Releases](https://github.com/fridorin/Skyblock-Translator-Mod/releases) · [1.5.0](release-notes/v1.5.0.md) · [MIT](LICENSE)

[Tính năng](#features) · [Cài đặt](#install) · [Thiết lập](#settings) · [Lệnh](#commands) · [Dịch và quyền riêng tư](#privacy) · [Từ điển](#dictionaries) · [Khắc phục sự cố](#help) · [Phát triển](#development)

**Lần đầu sử dụng** — mặc định mod dịch sang tiếng Nga và gửi văn bản chưa có trong từ điển tới Google Free. Mở **K → Translation**, chọn tiếng Việt và bật **Block internet requests** nếu muốn dùng ngoại tuyến.

<a id="features"></a>

## Tính năng

| Trong trò chơi | Nội dung có thể dịch |
| --- | --- |
| Trò chuyện | Kênh chung, nhóm, bang hội, sĩ quan, co-op và hệ thống. Mặc định không dịch tin nhắn riêng. |
| Nhiệm vụ và thế giới | Hội thoại NPC trong chat, tên NPC và quái, chữ nổi trong thế giới. |
| Vật phẩm | Tên, mô tả, độ hiếm, phù phép và kỹ năng. Có thể bật riêng tên và mô tả. |
| Giao diện | Tiêu đề kho đồ, danh sách người chơi (Tab) và bảng điểm bên cạnh. Mặc định không dịch bảng điểm. |
| Trả lời bằng tiếng Anh | Có thể xem và sửa bản nháp trước khi gửi. |

**Ví dụ từ ba từ điển có sẵn**

| English | Русский | Français | Tiếng Việt |
| --- | --- | --- | --- |
| Strength | Сила | Force | Sức mạnh |
| Defense | Защита | Défense | Phòng thủ |
| Your inventory is full! | Инвентарь заполнен! | Votre inventaire est plein ! | Túi đồ của bạn đã đầy! |

<a id="install"></a>

## Cài đặt

1. Cài [Fabric Loader](https://fabricmc.net/use/installer/) **0.19.5+**. Minecraft 26.4 và 26.4.1 cần **0.20.0+**.
2. Tải mod trên [Modrinth](https://modrinth.com/mod/skyblock-translator/versions) cùng với [Fabric API](https://modrinth.com/mod/fabric-api) và [YetAnotherConfigLib](https://modrinth.com/mod/yacl) (YACL). Chọn đúng phiên bản Minecraft cho cả ba tệp JAR rồi chép vào thư mục `mods` của bản cài Minecraft. [Mod Menu](https://modrinth.com/mod/modmenu) là tùy chọn.
3. Nhấn **K** hoặc gõ `/translator`. Trong **Translation**, chọn **Tiếng Việt** và lưu. Bạn cũng có thể gõ `/translator setlang vi`. Ngôn ngữ mặc định là tiếng Nga và mod chỉ hoạt động trên Hypixel theo mặc định.

| Minecraft | Java | Fabric API ≥ | YACL ≥ |
| --- | --- | --- | --- |
| 1.21.11 | 21 | 0.141.7 | 3.8.2 |
| 26.1.2 | 25 | 0.155.5 | 3.9.12 |
| 26.2 | 25 | 0.161.2 | 3.9.12 |
| 26.3 | 25 | 0.170.0 | 3.9.12 |
| 26.4 | 25 | 0.170.1 | 3.9.12 |
| 26.4.1 | 25 | 0.170.1 | 3.9.12 |

<a id="settings"></a>

## Thiết lập

Mở thiết lập bằng **K**, Mod Menu hoặc `/translator`. Giao diện có tiếng Anh, Pháp và Nga. Khi Minecraft dùng tiếng Việt, mod hiển thị giao diện tiếng Anh. Đích dịch được chọn riêng.

| Thẻ | Nội dung |
| --- | --- |
| Translation | Ngôn ngữ, dịch vụ, khóa API, mô hình, quyền cho từng loại nội dung, cập nhật từ điển và hạn mức AI. |
| Main | Bật mod, giới hạn trên Hypixel, tạm dừng bằng Shift và gán phím bật/tắt. Ban đầu chưa có phím bật/tắt. |
| Chat | Các kênh, hội thoại NPC, xem bản gốc khi rê chuột, cách hiển thị và bản nháp. |
| Game World | Bật riêng tên NPC, tên quái, chữ nổi và danh sách Tab. |
| Interface | Để tìm đồ trên sàn đấu giá, bật chú thích nhưng tắt dịch tên vật phẩm. Đây cũng là nơi chỉnh tiêu đề và bảng điểm. |
| Filters | Bỏ qua hồi chiêu, số sát thương, tiền tố mod, thống kê hầm ngục, thông báo Slayer, người vào/ra, lời nhắc nhấp chuột, giá Bazaar/BIN, mã ID, địa chỉ và ngày tháng. |
| Cache & Info | Xóa bộ nhớ đệm, tải lại tệp, kiểm tra quy tắc, lưu bản dịch cá nhân hoặc báo lỗi. |

### Hiển thị tin nhắn và phím điều khiển

- Có bốn chế độ. Separate Line và Append Below đặt bản dịch bên dưới. Inline thêm bản dịch trong ngoặc. Replace Original vẫn giữ lại tin nhắn có tương tác. Bật hiển thị bản gốc khi rê chuột để xem lại.
- Khi bật tùy chọn tạm dừng bằng **Shift**, hãy giữ phím trước khi trỏ vào vật phẩm để đọc bản gốc. Các tin nhắn cũ không thay đổi.
- Tính năng dịch tin nhắn gửi đi mặc định tắt. Bật để xem và sửa bản nháp tiếng Anh trước khi gửi. Dùng `/translator draft` để mở lại. Chế độ “Draft every message” xử lý cả tiếng Anh nhưng bỏ qua lệnh bắt đầu bằng `/`.

<a id="commands"></a>

## Lệnh

Lệnh chạy trên máy khách. Có thể thay `/translator` bằng `/переводчик`. Sau `toggle`, chọn một mục trong hàng.

| Lệnh | Tác dụng |
| --- | --- |
| `/translator` | Mở thiết lập. |
| `/translator toggle chat`, `toggle npc`, `toggle outgoing` | Bật/tắt dịch tin nhắn đến, hội thoại NPC hoặc bản nháp. |
| `/translator toggle tooltips`, `toggle titles`, `toggle scoreboard` | Bật/tắt dịch chú thích vật phẩm, tiêu đề kho đồ hoặc bảng điểm. |
| `/translator setlang vi` | Chọn ngôn ngữ đích như `vi`, `ru`, `fr`. Chọn `en` để tắt dịch. |
| `/translator setprovider BERGAMOT` | Chọn dịch vụ theo mã. Nhập khóa trong thiết lập nếu cần. |
| `/translator lookup Strength` | Tra cụm từ chính xác và xem nguồn từ điển. |
| `/translator add Strength = Sức mạnh` | Thêm hoặc thay thế một mục cá nhân. |
| `/translator copy-hand` | Sao chép chú thích gốc của vật phẩm trên tay chính thành mẫu JSON. |
| `/translator update` | Tải từ điển hiện tại từ GitHub (`ru`, `fr`, `vi`). |
| `/translator reload` | Đọc lại thiết lập và từ điển sau khi sửa tệp. |
| `/translator clear-cache` | Xóa bộ nhớ đệm bản dịch và văn bản hiển thị. |
| `/translator draft` | Mở lại bản nháp tiếng Anh đang chờ. |
| `/translator test` | Thử dịch một câu mẫu. Kiểm tra trực tuyến có thể tốn hạn mức. |
| `/translator status` | Xem ngôn ngữ, dịch vụ, kích thước từ điển, hàng đợi và lỗi gần nhất. |

**Mã dịch vụ dùng với `setprovider`**

| Dịch vụ | Mã |
| --- | --- |
| Google Free / Cloud | `GOOGLE_FREE`, `GOOGLE_CLOUD` |
| DeepL API Free / Pro | `DEEPL_FREE`, `DEEPL_PRO` |
| Microsoft Translator / Yandex Cloud | `AZURE`, `YANDEX` |
| LibreTranslate / MyMemory | `LIBRETRANSLATE`, `MYMEMORY` |
| OpenAI / Gemini / DeepSeek | `OPENAI`, `GEMINI`, `DEEPSEEK` |
| Bergamot | `BERGAMOT` |

<a id="privacy"></a>

## Dịch và quyền riêng tư

Mod tra từ điển trước. **Theo mặc định, văn bản chưa có trong từ điển được gửi tới Google Free.** Trong **K → Translation**, bạn có thể bật riêng quyền truy cập dịch vụ cho tin nhắn, NPC, vật phẩm và thế giới. Để chỉ dùng từ điển, giữ Google Free và bật **Block internet requests**. Tùy chọn này cũng dừng cập nhật từ điển.

### Dịch ngoại tuyến · thử nghiệm

1. Cho phép kết nối mạng, chọn tiếng Việt và nhấn **Download from English**. Kiểm tra dung lượng trước khi xác nhận. Mô hình Anh → Việt cần khoảng **36,9 MB**.
2. Chỉ tải chiều ngược lại nếu cần soạn tin nhắn tiếng Anh.
3. Chọn **Bergamot**, chặn kết nối mạng, lưu rồi chạy `/translator test`.

Danh mục Mozilla có 57 lựa chọn dịch từ tiếng Anh và 59 lựa chọn dịch sang tiếng Anh. Mod kiểm tra kích thước và SHA-256 của từng tệp, chạy trên một luồng nền và giải phóng mô hình sau 45 giây không sử dụng. Không cần cài phần mềm khác. Dòng quá dài hoặc không được hỗ trợ có thể giữ nguyên. Để gỡ mô hình, đóng trò chơi và xóa `config/skyblock_translator/bergamot/`.

### Dịch trực tuyến

- **Không cần khóa** — Google Free (không chính thức, có thể tạm chặn yêu cầu) và MyMemory (500 byte mỗi yêu cầu). Văn bản nằm trong URL.
- **Cần khóa API** — Google Cloud, DeepL API Free / Pro, Yandex Cloud, Microsoft Translator (Azure), LibreTranslate. Với Azure theo khu vực, dùng `key@region`.
- **AI tùy chọn** — OpenAI, Gemini và DeepSeek có thể tính phí theo token. Giới hạn mặc định chung là 12 yêu cầu mỗi phút. Hãy đặt hạn mức chi tiêu tại nhà cung cấp.

Khóa lưu dưới dạng văn bản thuần trong `config.json`. Không chia sẻ tệp này. Chế độ dự phòng qua Google mặc định tắt và không áp dụng cho AI hoặc Bergamot.

<a id="dictionaries"></a>

## Từ điển

Mở **K → Cache & Info → Check or edit a translation**. Nhập câu tiếng Anh để kiểm tra quy tắc, sau đó lưu bản dịch cá nhân. Bạn cũng có thể dùng `/translator add Strength = Sức mạnh`.

Các mục trong `config/skyblock_translator/user_dictionary.json` được ưu tiên cho mọi ngôn ngữ. Chạy `/translator reload` sau khi sửa tệp. Các bản cập nhật từ GitHub thay thế bản tải về của từ điển tiếng Việt, Nga và Pháp, đồng thời giữ lại các mục cá nhân.

**Suggest on GitHub** mở mẫu đề xuất. Xóa thông tin riêng tư trước khi mở vì GitHub nhận cả hai trường và mã ngôn ngữ ngay khi trang mở. Bạn quyết định có gửi hay không. Người quản lý sẽ xem xét trước khi đưa vào từ điển chung.

### Tệp và quy tắc tùy chỉnh

Trong `config/skyblock_translator/`, `config.json` lưu thiết lập, `dictionary_<lang>.json` là từ điển đã tải và `cache_v3_<lang>.json` lưu kết quả dùng lại. Mục thông thường hết hạn sau bảy ngày. Mặc định mod không ghi bản dịch chat và NPC vào bộ nhớ đệm trên đĩa. Bản nháp luôn được loại trừ.

Với vật phẩm có nhiều dòng, chạy `/translator copy-hand`, điền giá trị rồi gộp vào `user_dictionary.json`. Giá trị trống sẽ bị bỏ qua. Mục đầu dịch tên, mục sau giữ số thay đổi bằng `$1`. Bật biểu thức chính quy ở **Main** để dùng quy tắc `r:`.

```json
{
  "training sword": "Kiếm tập luyện",
  "r:^Defense: (\\d+)$": "Phòng thủ: $1"
}
```

<a id="help"></a>

## Khắc phục sự cố

| Hiện tượng | Cách kiểm tra |
| --- | --- |
| Không có bản dịch | Kiểm tra `/translator status`, giới hạn Hypixel, Shift và ngôn ngữ. Thử `/translator lookup Strength`. |
| Chỉ dịch một số dòng | Kiểm tra kênh, bộ lọc và quyền truy cập dịch vụ. Chạy `/translator test`. Có thể thiếu mô hình, ngôn ngữ chưa được hỗ trợ hoặc hết hạn mức. |
| Không thấy thay đổi | Tải lại tệp, kiểm tra quy tắc khớp và từ điển cá nhân trước khi xóa bộ nhớ đệm. |

**[Báo lỗi](https://github.com/fridorin/Skyblock-Translator-Mod/issues)** — Ghi phiên bản trò chơi, mod, thư viện, dịch vụ, các bước tái hiện và ví dụ đã ẩn thông tin cá nhân. Xóa khóa và tin nhắn riêng.

Hãy đọc [quy định của Hypixel](https://support.hypixel.net/hc/en-us/articles/6472550754962-Hypixel-Allowed-Modifications).

<a id="development"></a>

## Phát triển

Stonecutter biên dịch các phiên bản từ cùng [mã nguồn Java](src/main/java/ru/fridorin/translator/TranslatorModClient.java). [Mixin](src/main/java/ru/fridorin/translator/mixin/ItemStackMixin.java) lấy văn bản từ máy khách. [Các dịch vụ](src/main/java/ru/fridorin/translator/service/TranslationService.java) xử lý bộ lọc, từ điển, mô hình cục bộ và API. [Giao diện](src/main/java/ru/fridorin/translator/gui/TranslatorConfigScreen.java) và [cấu hình](src/main/java/ru/fridorin/translator/config/TranslatorConfig.java) điều khiển các chức năng này.

Biên dịch và kiểm thử một phiên bản với JDK 25. Trên Windows, thay `./gradlew` bằng `gradlew.bat`.

```sh
./gradlew :26.4.1:build
./gradlew :26.4.1:runClient
```

Tệp JAR nằm trong `versions/26.4.1/build/libs/`. Xem [hướng dẫn đóng góp](CONTRIBUTING.md) để biên dịch mọi phiên bản, kiểm tra từ điển và phát hành tự động. Cảm ơn Ngô Trung Kiên đã đóng góp [từ điển tiếng Việt](https://github.com/fridorin/Skyblock-Translator-Mod/pull/5).
