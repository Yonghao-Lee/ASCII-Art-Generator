# Java ASCII Art Generator

A command-line tool for converting standard images into high-quality ASCII art using multi-resolution brightness matching.

## Features
* **Interactive Shell:** A command-line interface supporting real-time adjustments to character sets, resolution, and output formats.
* **Sub-Image Matching:** Divides images into squares and matches each to the character with the closest brightness level.
* **Performance Caching:** Caches brightness matrices to allow near-instant regeneration of art when only character sets are modified.
* **Multiple Output Formats:** Supports rendering directly to the console or generating formatted HTML files.

## Core Logic
* **Image Padding:** Automatically pads images to power-of-2 dimensions to ensure clean division into sub-images.
* **Luminance Calculation:** Uses the relative luminance formula to determine brightness:
  $$Brightness = \frac{(R \cdot 0.2126 + G \cdot 0.7152 + B \cdot 0.0722)}{255.0}$$
* **Character Normalization:** Linearly stretches the character set brightness so the darkest character represents 0.0 and the brightest represents 1.0.

## Requirements
* Java 8 or higher.
* Standard Java libraries: `javax.imageio`, `java.awt`.

## Usage
1. Compile the project files.
2. Launch the application: 
   ```bash
   java ascii_art.Shell <image_path>

