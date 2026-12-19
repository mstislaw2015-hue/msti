import os
from PIL import Image, ImageDraw

OUT = "src/main/resources/assets/minecraft/textures/gui"

PANEL = (255, 255, 255, 38)
EDGE = (255, 255, 255, 120)
SLOT = (0, 0, 0, 80)
SLOT_EDGE = (255, 255, 255, 70)
DARK = (0, 0, 0, 100)

def box(d, x, y, w, h, fill, edge):
    d.rectangle([x, y, x + w - 1, y + h - 1], fill=fill, outline=edge)

def slot(d, x, y):
    box(d, x - 1, y - 1, 18, 18, SLOT, SLOT_EDGE)

def save(img, name):
    path = os.path.join(OUT, name)
    os.makedirs(os.path.dirname(path), exist_ok=True)
    img.save(path)

def inventory():
    img = Image.new("RGBA", (256, 256), (0, 0, 0, 0))
    d = ImageDraw.Draw(img)
    box(d, 0, 0, 176, 166, PANEL, EDGE)
    box(d, 25, 7, 52, 70, DARK, SLOT_EDGE)
    for i in range(4):
        slot(d, 8, 8 + 18 * i)
    slot(d, 77, 62)
    for r in range(2):
        for c in range(2):
            slot(d, 98 + 18 * c, 18 + 18 * r)
    slot(d, 154, 28)
    d.polygon([(134, 33), (146, 33), (146, 29), (152, 36), (146, 43), (146, 39), (134, 39)], fill=(255, 255, 255, 110))
    for r in range(3):
        for c in range(9):
            slot(d, 8 + 18 * c, 84 + 18 * r)
    for c in range(9):
        slot(d, 8 + 18 * c, 142)
    save(img, "container/inventory.png")

def creative_items():
    img = Image.new("RGBA", (256, 256), (0, 0, 0, 0))
    d = ImageDraw.Draw(img)
    box(d, 0, 0, 195, 136, PANEL, EDGE)
    for r in range(5):
        for c in range(9):
            slot(d, 9 + 18 * c, 18 + 18 * r)
    for c in range(9):
        slot(d, 9 + 18 * c, 112)
    box(d, 174, 17, 14, 112, DARK, SLOT_EDGE)
    box(d, 232, 0, 12, 15, (255, 255, 255, 150), EDGE)
    box(d, 244, 0, 12, 15, (255, 255, 255, 50), SLOT_EDGE)
    save(img, "container/creative_inventory/tab_items.png")

if __name__ == "__main__":
    inventory()
    creative_items()
    print("glass textures done")
