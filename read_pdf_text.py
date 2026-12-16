import re
import zlib

pdf_path = r"C:\Users\Sala203_Pc02\Downloads\archivo_2026121581019 (2).pdf"
with open(pdf_path, "rb") as f:
    content = f.read()

# Let's use pypdf if possible, or if not, let's extract strings from streams or objects
# Wait, can we install pypdf locally or use python to extract text using a simpler approach?
# Let's check if there are text objects in the PDF or if we can use python's regex to find text.
# Actually, let's look at all strings in the PDF using a robust text extractor regex.
# PDF strings are often in (...) or <...>
strings = re.findall(rb"\((.*?)\)", content)
print(f"Total string matches: {len(strings)}")

decoded_lines = []
for s in strings:
    try:
        # try decoding as latin1 or utf-8
        decoded = s.decode("utf-8", errors="ignore")
        if len(decoded.strip()) > 1:
            decoded_lines.append(decoded)
    except:
        pass

print(f"Filtered lines: {len(decoded_lines)}")
for line in decoded_lines[:300]:
    print(line)
