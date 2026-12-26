import 'dart:io';

import 'package:flutter_test/flutter_test.dart';

void main() {
  const android = '4.18.0';
  const ios = '4.18.1';

  String read(String path) => File(path).readAsStringSync();

  test('Gradle pins the Android release', () {
    expect(
      read('android/build.gradle.kts'),
      contains('val diditAuthNativeVersion = "$android"'),
    );
  });

  test('CocoaPods and Swift Package Manager pin the same iOS release', () {
    expect(
      read('ios/didit_auth.podspec'),
      contains("didit_auth_native_version = '$ios'"),
    );
    expect(
      read('ios/didit_auth/Package.swift'),
      contains('sdk-ios.git", exact: "$ios"'),
    );
  });

  test('the README names both native releases', () {
    final readme = read('README.md');
    expect(readme, contains('me.didit:didit-auth:$android`'));
    expect(readme, contains('sdk-ios/$ios/DiditSDK.podspec'));
  });
}
