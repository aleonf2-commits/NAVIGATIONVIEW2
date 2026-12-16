import re
import zlib

pdf_path = r"C:\Users\Sala203_Pc02\Downloads\archivo_2026121581019 (2).pdf"
with open(pdf_path, "rb") as f:
    content = f.read()

# Find all streams
stream_matches = re.finditer(b"stream\r?\n(.*?)\r?\nendstream", content, re.DOTALL)
count = 0
for m in stream_matches:
    stream_data = m.group(1)
    try:
        decompressed = zlib.decompress(stream_data)
        # Check if it looks like JPEG or text or PDF content
        if decompressed.startswith(b"\xff\xd8"):
            with open(f"C:/Users/Sala203_Pc02/AndroidStudioProjects/abvq/pdf_images/image_{count}.jpg", "wb") as img_f:
                img_f.write(decompressed)
            print(f"Extracted JPEG image {count}, size: {len(decompressed)}")
            count += 1
        elif b"BT" in decompressed and b"ET" in decompressed:
            print(f"Decompressed stream {count} has text (BT...ET)")
            # Try to extract text inside parentheses
            texts = re.findall(rb"\((.*?)\)", decompressed)
            for t in texts:
                try:
                    print("  text:", t.decode("utf-8", errors="ignore"))
                except:
                    pass
    except Exception as e:
        pass
