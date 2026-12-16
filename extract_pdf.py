import re

pdf_path = r"C:\Users\Sala203_Pc02\Downloads\archivo_2026121581019 (2).pdf"
with open(pdf_path, "rb") as f:
    content = f.read()

# Find all text strings in parentheses or streams
# PDFs often store text in Tj or TJ operators, or inside streams.
# Let's extract all readable ASCII / UTF-16 / latin1 text or streams.
print("File size:", len(content))

# Let's search for BT ... ET blocks or text strings
text_matches = re.findall(r"\((.*?)\)\s*Tj", content.decode("latin1", errors="ignore"))
print("Tj matches:", len(text_matches))
for m in text_matches[:50]:
    print(m)

# Also try searching for stream contents
streams = re.findall(r"stream\r?\n(.*?)\r?\nendstream", content.decode("latin1", errors="ignore"), re.DOTALL)
print("Streams found:", len(streams))
for i, s in enumerate(streams):
    print(f"--- Stream {i} ---")
    print(s[:500])
