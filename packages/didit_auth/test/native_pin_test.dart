import 'dart:io';

import 'package:flutter_test/flutter_test.dart';

void main() {
  const androidVersion = '4.18.0';
  const iosVersion = '4.18.1';

  String read(String path) => File(path).readAsStringSync();

  test('native pins match the release for each platform', () {
    final android = RegExp(
      r'val diditAuthNativeVersion = "([^"]+)"',
    ).firstMatch(read('android/build.gradle.kts'))?.group(1);
    final podspec = RegExp(
      r"didit_auth_native_version = '([^']+)'",
    ).firstMatch(read('ios/didit_auth.podspec'))?.group(1);
    final swiftPackage = RegExp(
      r'exact: "([^"]+)"',
    ).firstMatch(read('ios/didit_auth/Package.swift'))?.group(1);

    expect(android, androidVersion);
    expect(podspec, iosVersion);
    expect(swiftPackage, iosVersion);
  });

  test('the plugin requires Auth when the app selects a verification pod', () {
    final podspec = read('ios/didit_auth.podspec');
    expect(
      podspec.contains(
        "s.dependency 'DiditSDK/Auth', didit_auth_native_version",
      ),
      isTrue,
    );
  });

  test('the README names both native releases', () {
    final readme = read('README.md');
    expect(readme.contains('me.didit:didit-auth:$androidVersion`'), isTrue);
    expect(readme.contains('sdk-ios/$iosVersion/DiditSDK.podspec'), isTrue);
  });
}
