# QR Code Java

A small Java example that generates a QR code as a PNG image and decodes it
again using [ZXing](https://github.com/zxing/zxing).

## Requirements

- JDK 8 or later
- ZXing 3.6.0 `core` and `javase` libraries

This repository does not include a Maven or Gradle build file. Add both ZXing
libraries to your IDE or Java classpath. For Maven-based projects, the
dependencies are:

```xml
<dependency>
  <groupId>com.google.zxing</groupId>
  <artifactId>core</artifactId>
  <version>3.6.0</version>
</dependency>
<dependency>
  <groupId>com.google.zxing</groupId>
  <artifactId>javase</artifactId>
  <version>3.6.0</version>
</dependency>
```

## Run

Run either class's `main` method from the repository root:

- `com.qrcode.demo.QRCodeGenerator` writes a 300-by-300 PNG QR code to
  `resources/generated_qr/qr_code.png`. The example encodes
  `https://infinitecastle.dev`; change the `text` value in
  `QRCodeGenerator.java` to encode different content.
- `com.qrcode.demo.QRCodeDecoder` reads that image and prints the decoded
  result.

The generated image is included in the repository:

![Example generated QR code](resources/generated_qr/qr_code.png)
