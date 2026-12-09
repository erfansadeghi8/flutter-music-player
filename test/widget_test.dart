import 'package:flutter_test/flutter_test.dart';
import 'package:get/get.dart';
import 'package:music_player/core/theme/themeCustomer.dart';
import 'package:music_player/routes/Pages.dart';
import 'package:music_player/routes/router.dart';

void main() {
  setUp(() {
    Get.testMode = true;
  });

  tearDown(() {
    Get.reset();
  });

  test('AppRouter defines expected route names', () {
    expect(AppRouter.welcomepage, '/welcomepage');
    expect(AppRouter.mainscreen, '/mainscreen');
    expect(AppRouter.homescreen, '/homescreen');
    expect(AppRouter.equalizerPage, '/equalizerPage');
    expect(AppRouter.seeRecentlyPage, '/seeRecentlyPage');
    expect(AppRouter.libraryListPage, '/librarylistpage');
  });

  test('AppPages registers all routes', () {
    final names = AppPages.pages.map((p) => p.name).toList();
    expect(names, contains(AppRouter.welcomepage));
    expect(names, contains(AppRouter.mainscreen));
    expect(names, contains(AppRouter.homescreen));
    expect(names, contains(AppRouter.equalizerPage));
    expect(names, contains(AppRouter.seeRecentlyPage));
    expect(names, contains(AppRouter.libraryListPage));
  });

  testWidgets('GetMaterialApp builds with AppPages', (WidgetTester tester) async {
    await tester.pumpWidget(
      GetMaterialApp(
        initialRoute: AppRouter.welcomepage,
        getPages: AppPages.pages,
        theme: ThemeCustomer().themelightMode,
      ),
    );
    await tester.pump();

    expect(find.byType(GetMaterialApp), findsOneWidget);
  });
}
