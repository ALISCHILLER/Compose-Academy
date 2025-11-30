package com.msa.composeacademy.ui

import androidx.compose.runtime.Composable
import com.msa.composeacademy.Introduction.InstallationScreen
import com.msa.composeacademy.Introduction.IntroductionScreen
import com.msa.composeacademy.Introduction.OverviewScreen
import com.msa.composeacademy.Navigation.BottomNavigationScreen
import com.msa.composeacademy.Navigation.DeepLinkingScreen
import com.msa.composeacademy.Navigation.NavigationAnimationsScreen
import com.msa.composeacademy.Navigation.NavigationScreen
import com.msa.composeacademy.Navigation.NavigationWithViewModelScreen
import com.msa.composeacademy.Navigation.NestedNavigationScreen
import com.msa.composeacademy.animations.AdvancedAnimationScreen
import com.msa.composeacademy.animations.AnimatedVisibilityScreen
import com.msa.composeacademy.animations.CustomAnimationsScreen
import com.msa.composeacademy.animations.GestureAnimationsScreen
import com.msa.composeacademy.animations.SimpleAnimationScreen
import com.msa.composeacademy.animations.TransitionAnimationsScreen
import com.msa.composeacademy.advancedTopics.ComplexAnimationsScreen
import com.msa.composeacademy.advancedTopics.IntegrationWithLibrariesScreen
import com.msa.composeacademy.advancedTopics.InputHandlingScreen
import com.msa.composeacademy.advancedTopics.SideEffectsScreen
import com.msa.composeacademy.advancedTopics.ThemingScreen
import com.msa.composeacademy.basics.ButtonScreen
import com.msa.composeacademy.basics.ColorAndTypographyScreen
import com.msa.composeacademy.basics.IconScreen
import com.msa.composeacademy.basics.ImageScreen
import com.msa.composeacademy.basics.InputFieldScreen
import com.msa.composeacademy.basics.TextScreen
import com.msa.composeacademy.bestPractices.CodeOrganizationScreen
import com.msa.composeacademy.bestPractices.DesignPrinciplesScreen
import com.msa.composeacademy.bestPractices.PerformanceOptimizationScreen
import com.msa.composeacademy.dataHandling.DataClassExampleScreen
import com.msa.composeacademy.dataHandling.DataStateManagementScreen
import com.msa.composeacademy.dataHandling.LazyColumnScreen
import com.msa.composeacademy.dataHandling.PagingScreen
import com.msa.composeacademy.dataHandling.RetrofitIntegrationScreen
import com.msa.composeacademy.dataHandling.RoomDatabaseScreen
import com.msa.composeacademy.dataHandling.ViewModelIntegrationScreen as DataViewModelIntegrationScreen
import com.msa.composeacademy.finalProject.FinalProjectDetails
import com.msa.composeacademy.finalProject.FinalProjectResources
import com.msa.composeacademy.finalProject.FinalProjectScreen
import com.msa.composeacademy.layouts.BoxScreen
import com.msa.composeacademy.layouts.ColumnRowScreen
import com.msa.composeacademy.layouts.ConstraintLayoutScreen
import com.msa.composeacademy.layouts.CustomLayoutsScreen
import com.msa.composeacademy.layouts.GridLayoutsScreen
import com.msa.composeacademy.layouts.ResponsiveLayoutsScreen
import com.msa.composeacademy.layouts.ScaffoldExampleScreen
import com.msa.composeacademy.stateManagement.LiveDataIntegrationScreen
import com.msa.composeacademy.stateManagement.MutableStateOfScreen
import com.msa.composeacademy.stateManagement.RememberScreen
import com.msa.composeacademy.stateManagement.StateBasicsScreen
import com.msa.composeacademy.stateManagement.StateFlowIntegrationScreen
import com.msa.composeacademy.stateManagement.StateHoistingScreen
import com.msa.composeacademy.stateManagement.ViewModelIntegrationScreen as StateViewModelIntegrationScreen
import com.msa.composeacademy.testing.ComponentTestingScreen
import com.msa.composeacademy.testing.MockingScreen
import com.msa.composeacademy.testing.UIAutomationTestingScreen

/**
 * اطلاعات ساختاری دوره و مسیرهای ناوبری.
 */
data class Lesson(
    val title: String,
    val description: String,
    val route: String,
    val content: @Composable () -> Unit,
    val level: String = "مقدماتی",
    val duration: String = "۵ دقیقه",
    val tags: List<String> = emptyList(),
    val highlight: Boolean = false
)

data class LessonSection(
    val title: String,
    val summary: String,
    val lessons: List<Lesson>
)

fun composeAcademyCatalog(): List<LessonSection> = listOf(
    LessonSection(
        title = "مقدمه",
        summary = "شروع سریع با Jetpack Compose و راه‌اندازی محیط",
        lessons = listOf(
            Lesson(
                title = "آشنایی اولیه",
                description = "نمای کلی از Compose و مزایای معماری Declarative.",
                route = "introduction/intro",
                content = { IntroductionScreen() },
                duration = "۶ دقیقه",
                tags = listOf("Jetpack Compose", "Declarative"),
                highlight = true
            ),
            Lesson(
                title = "نصب و راه‌اندازی",
                description = "گام‌های عملی برای آماده‌سازی محیط توسعه.",
                route = "introduction/install",
                content = { InstallationScreen() },
                tags = listOf("Android Studio", "SDK")
            ),
            Lesson(
                title = "مرور مفاهیم",
                description = "نگاه اجمالی به مفاهیم کلیدی Compose.",
                route = "introduction/overview",
                content = { OverviewScreen() },
                level = "مرور کلی",
                tags = listOf("DSL", "Material3")
            )
        )
    ),
    LessonSection(
        title = "مبانی",
        summary = "کامپوننت‌های پایه Material3 برای ساخت UI",
        lessons = listOf(
            Lesson(
                title = "Text",
                description = "نمایش متن و شخصی‌سازی تایپوگرافی.",
                route = "basics/text",
                content = { TextScreen() },
                tags = listOf("Typography")
            ),
            Lesson(
                title = "Button",
                description = "کار با دکمه‌ها و اکشن‌های کاربر.",
                route = "basics/button",
                content = { ButtonScreen() },
                tags = listOf("Material3")
            ),
            Lesson(
                title = "Image",
                description = "نمایش و مدیریت تصاویر در Compose.",
                route = "basics/image",
                content = { ImageScreen() },
                tags = listOf("Painter")
            ),
            Lesson(
                title = "Input Field",
                description = "ورودی کاربر با TextField و مدیریت داده.",
                route = "basics/input",
                content = { InputFieldScreen() },
                tags = listOf("Form")
            ),
            Lesson(
                title = "Icon",
                description = "استفاده از آیکون‌ها و شخصی‌سازی آن‌ها.",
                route = "basics/icon",
                content = { IconScreen() },
                tags = listOf("Vector")
            ),
            Lesson(
                title = "رنگ و تایپوگرافی",
                description = "کار با پالت رنگ و سبک‌های متنی.",
                route = "basics/colors",
                content = { ColorAndTypographyScreen() },
                tags = listOf("Theme")
            )
        )
    ),
    LessonSection(
        title = "مدیریت وضعیت",
        summary = "انواع state و ادغام با ViewModel/LiveData/StateFlow",
        lessons = listOf(
            Lesson(
                title = "مبانی State",
                description = "شمارنده ساده برای درک تغییر وضعیت.",
                route = "state/basics",
                content = { StateBasicsScreen() },
                tags = listOf("State", "Counter"),
                highlight = true
            ),
            Lesson(
                title = "Remember",
                description = "حفظ مقادیر بین رندرها با remember.",
                route = "state/remember",
                content = { RememberScreen() },
                tags = listOf("Lifecycle")
            ),
            Lesson(
                title = "MutableStateOf",
                description = "استفاده مستقیم از mutableStateOf در UI.",
                route = "state/mutable-state",
                content = { MutableStateOfScreen() },
                tags = listOf("MutableState")
            ),
            Lesson(
                title = "State Hoisting",
                description = "بالا بردن وضعیت برای کامپوننت‌های قابل استفاده مجدد.",
                route = "state/hoisting",
                content = { StateHoistingScreen() },
                tags = listOf("Hoisting", "Reusable")
            ),
            Lesson(
                title = "ViewModel",
                description = "اتصال ViewModel به کامپوز و مدیریت رویدادها.",
                route = "state/viewmodel",
                content = { StateViewModelIntegrationScreen() },
                level = "متوسط",
                tags = listOf("ViewModel")
            ),
            Lesson(
                title = "LiveData",
                description = "ادغام جریان داده LiveData با UI.",
                route = "state/livedata",
                content = { LiveDataIntegrationScreen() },
                level = "متوسط",
                tags = listOf("LiveData")
            ),
            Lesson(
                title = "StateFlow",
                description = "مدیریت جریان داده با StateFlow در Compose.",
                route = "state/stateflow",
                content = { StateFlowIntegrationScreen() },
                level = "پیشرفته",
                tags = listOf("StateFlow", "Coroutines")
            )
        )
    ),
    LessonSection(
        title = "چیدمان‌ها",
        summary = "از ساختارهای ساده تا لایه‌بندی‌های واکنش‌گرا",
        lessons = listOf(
            Lesson(
                title = "Column & Row",
                description = "ساخت فرم‌های خطی و ترکیب چیدمان‌ها.",
                route = "layouts/column-row",
                content = { ColumnRowScreen() },
                tags = listOf("Row", "Column")
            ),
            Lesson(
                title = "Box",
                description = "هم‌پوشانی ویوها و کنترل Z-Index.",
                route = "layouts/box",
                content = { BoxScreen() },
                tags = listOf("Overlay")
            ),
            Lesson(
                title = "ConstraintLayout",
                description = "چیدمان پیچیده با محدودیت‌های دقیق.",
                route = "layouts/constraint",
                content = { ConstraintLayoutScreen() },
                level = "متوسط",
                tags = listOf("Constraints")
            ),
            Lesson(
                title = "چیدمان سفارشی",
                description = "ساخت Layout اختصاصی با قوانین دلخواه.",
                route = "layouts/custom",
                content = { CustomLayoutsScreen() },
                level = "پیشرفته",
                tags = listOf("MeasurePolicy")
            ),
            Lesson(
                title = "چیدمان واکنش‌گرا",
                description = "تنظیم UI بر اساس اندازه و جهت صفحه.",
                route = "layouts/responsive",
                content = { ResponsiveLayoutsScreen() },
                level = "متوسط",
                tags = listOf("WindowSizeClass")
            ),
            Lesson(
                title = "چیدمان شبکه‌ای",
                description = "گرید کارت‌ها با LazyVerticalGrid.",
                route = "layouts/grid",
                content = { GridLayoutsScreen() },
                tags = listOf("Grid")
            ),
            Lesson(
                title = "Scaffold کامل",
                description = "نمونه‌ای از TopBar، FAB و محتوای اصلی.",
                route = "layouts/scaffold",
                content = { ScaffoldExampleScreen() },
                tags = listOf("Scaffold", "FAB"),
                highlight = true
            )
        )
    ),
    LessonSection(
        title = "ناوبری",
        summary = "از ناوبری ساده تا انیمیشن و دیپ‌لینک",
        lessons = listOf(
            Lesson(
                title = "NavHost پایه",
                description = "ساخت جریان ساده دو صفحه‌ای.",
                route = "navigation/basic",
                content = { NavigationScreen() },
                tags = listOf("NavHost"),
                highlight = true
            ),
            Lesson(
                title = "ناوبری تو در تو",
                description = "مدیریت گراف‌های فرزند با Nested Navigation.",
                route = "navigation/nested",
                content = { NestedNavigationScreen() },
                level = "متوسط",
                tags = listOf("Nested Graph")
            ),
            Lesson(
                title = "ناوبری از پایین",
                description = "پیاده‌سازی BottomNavigation با مسیرهای جداگانه.",
                route = "navigation/bottom",
                content = { BottomNavigationScreen() },
                tags = listOf("BottomBar")
            ),
            Lesson(
                title = "Nav + ViewModel",
                description = "همگام‌سازی وضعیت با ViewModel در مسیرها.",
                route = "navigation/viewmodel",
                content = { NavigationWithViewModelScreen() },
                level = "متوسط",
                tags = listOf("ViewModel")
            ),
            Lesson(
                title = "دیپ‌لینکینگ",
                description = "باز کردن صفحات با لینک‌های خارجی و آرگومان.",
                route = "navigation/deeplink",
                content = { DeepLinkingScreen() },
                level = "متوسط",
                tags = listOf("DeepLink")
            ),
            Lesson(
                title = "انیمیشن ناوبری",
                description = "حرکت نرم بین مقاصد با انیمیشن.",
                route = "navigation/animations",
                content = { NavigationAnimationsScreen() },
                level = "پیشرفته",
                tags = listOf("Animation", "Navigation")
            )
        )
    ),
    LessonSection(
        title = "مدیریت داده",
        summary = "لیست‌ها، پایگاه داده، Retrofit و Paging",
        lessons = listOf(
            Lesson(
                title = "LazyColumn",
                description = "لیست‌های بهینه برای داده‌های زیاد.",
                route = "data/lazycolumn",
                content = { LazyColumnScreen() },
                tags = listOf("List")
            ),
            Lesson(
                title = "ViewModel داده",
                description = "اشتراک ViewModel برای بارگذاری داده.",
                route = "data/viewmodel",
                content = { DataViewModelIntegrationScreen() },
                level = "متوسط",
                tags = listOf("ViewModel", "Repository")
            ),
            Lesson(
                title = "Data Class",
                description = "تعریف مدل داده و نمایش لیست.",
                route = "data/dataclass",
                content = { DataClassExampleScreen() },
                tags = listOf("Model")
            ),
            Lesson(
                title = "Room",
                description = "نمونه CRUD با Room Database.",
                route = "data/room",
                content = { RoomDatabaseScreen() },
                level = "متوسط",
                tags = listOf("Room")
            ),
            Lesson(
                title = "Retrofit",
                description = "دریافت داده از API با Retrofit.",
                route = "data/retrofit",
                content = { RetrofitIntegrationScreen() },
                level = "متوسط",
                tags = listOf("Retrofit")
            ),
            Lesson(
                title = "مدیریت وضعیت داده",
                description = "حالات Loading/Success/Error در UI.",
                route = "data/state",
                content = { DataStateManagementScreen() },
                tags = listOf("Loading")
            ),
            Lesson(
                title = "Paging",
                description = "بارگذاری مرحله‌ای داده‌های زیاد.",
                route = "data/paging",
                content = { PagingScreen() },
                level = "پیشرفته",
                tags = listOf("Paging")
            )
        )
    ),
    LessonSection(
        title = "انیمیشن‌ها",
        summary = "نمونه‌های متنوع از ساده تا ژست‌محور",
        lessons = listOf(
            Lesson(
                title = "انیمیشن ساده",
                description = "حرکات پایه با animate* API.",
                route = "animations/simple",
                content = { SimpleAnimationScreen() },
                tags = listOf("animate*"),
                highlight = true
            ),
            Lesson(
                title = "انیمیشن پیشرفته",
                description = "زمان‌بندی و کِی‌فریم‌های پیچیده.",
                route = "animations/advanced",
                content = { AdvancedAnimationScreen() },
                level = "پیشرفته",
                tags = listOf("Keyframes")
            ),
            Lesson(
                title = "AnimatedVisibility",
                description = "کنترل ورود و خروج ویو با افکت.",
                route = "animations/visibility",
                content = { AnimatedVisibilityScreen() },
                tags = listOf("Visibility")
            ),
            Lesson(
                title = "Transition",
                description = "هماهنگی چند انیمیشن با هم.",
                route = "animations/transition",
                content = { TransitionAnimationsScreen() },
                level = "متوسط",
                tags = listOf("Transition")
            ),
            Lesson(
                title = "ژست‌ها",
                description = "تعامل کاربر با Gesture و انیمیشن.",
                route = "animations/gestures",
                content = { GestureAnimationsScreen() },
                tags = listOf("Gesture")
            ),
            Lesson(
                title = "انیمیشن سفارشی",
                description = "طراحی حرکت‌های اختصاصی.",
                route = "animations/custom",
                content = { CustomAnimationsScreen() },
                level = "پیشرفته",
                tags = listOf("Custom")
            )
        )
    ),
    LessonSection(
        title = "تست",
        summary = "از تست کامپوننت تا اتوماسیون UI",
        lessons = listOf(
            Lesson(
                title = "تست کامپوننت",
                description = "پوشش UI با تست‌های واحد Compose.",
                route = "testing/components",
                content = { ComponentTestingScreen() },
                tags = listOf("Unit Test")
            ),
            Lesson(
                title = "اتوماسیون UI",
                description = "نوشتن سناریوهای Espresso برای Compose.",
                route = "testing/ui-automation",
                content = { UIAutomationTestingScreen() },
                level = "متوسط",
                tags = listOf("Espresso")
            ),
            Lesson(
                title = "Mocking",
                description = "شبیه‌سازی وابستگی‌ها در تست.",
                route = "testing/mocking",
                content = { MockingScreen() },
                level = "متوسط",
                tags = listOf("Mockk", "Mockito")
            )
        )
    ),
    LessonSection(
        title = "بهترین شیوه‌ها",
        summary = "اصول طراحی، عملکرد و سازمان‌دهی کد",
        lessons = listOf(
            Lesson(
                title = "اصول طراحی",
                description = "قواعد طراحی UI/UX در Compose.",
                route = "best-practices/design",
                content = { DesignPrinciplesScreen() },
                tags = listOf("Design")
            ),
            Lesson(
                title = "بهینه‌سازی عملکرد",
                description = "نکات Performance برای UI روان.",
                route = "best-practices/performance",
                content = { PerformanceOptimizationScreen() },
                level = "پیشرفته",
                tags = listOf("Performance")
            ),
            Lesson(
                title = "سازمان‌دهی کد",
                description = "ساختار پوشه و ماژول‌های تمیز.",
                route = "best-practices/organization",
                content = { CodeOrganizationScreen() },
                tags = listOf("Architecture")
            )
        )
    ),
    LessonSection(
        title = "موضوعات پیشرفته",
        summary = "SideEffect، تمینگ و ادغام کتابخانه‌ها",
        lessons = listOf(
            Lesson(
                title = "SideEffects",
                description = "مدیریت اثرات جانبی در چرخه کامپوز.",
                route = "advanced/side-effects",
                content = { SideEffectsScreen() },
                level = "متوسط",
                tags = listOf("SideEffect")
            ),
            Lesson(
                title = "تمینگ پیشرفته",
                description = "کنترل Theme و رنگ‌ها در سطح اپ.",
                route = "advanced/theming",
                content = { ThemingScreen() },
                tags = listOf("Theme")
            ),
            Lesson(
                title = "انیمیشن پیچیده",
                description = "الگوهای حرکتی چند مرحله‌ای.",
                route = "advanced/complex-animation",
                content = { ComplexAnimationsScreen() },
                level = "پیشرفته",
                tags = listOf("Animation")
            ),
            Lesson(
                title = "تعامل ورودی",
                description = "مدیریت Gesture و تعاملات دقیق.",
                route = "advanced/input",
                content = { InputHandlingScreen() },
                level = "متوسط",
                tags = listOf("Input")
            ),
            Lesson(
                title = "ادغام کتابخانه",
                description = "نمونه ادغام Compose با کتابخانه‌های بیرونی.",
                route = "advanced/integration",
                content = { IntegrationWithLibrariesScreen() },
                level = "پیشرفته",
                tags = listOf("Integration")
            )
        )
    ),
    LessonSection(
        title = "پروژه نهایی",
        summary = "جمع‌بندی و منابع تکمیلی برای انتشار اپ",
        lessons = listOf(
            Lesson(
                title = "معرفی پروژه",
                description = "شرح اهداف و خروجی نهایی.",
                route = "final/overview",
                content = { FinalProjectScreen() },
                tags = listOf("Roadmap"),
                highlight = true
            ),
            Lesson(
                title = "جزئیات پروژه",
                description = "Feature لیست و مسیر توسعه.",
                route = "final/details",
                content = { FinalProjectDetails() },
                tags = listOf("Scope")
            ),
            Lesson(
                title = "منابع پروژه",
                description = "لینک‌ها و ابزارهای مورد نیاز.",
                route = "final/resources",
                content = { FinalProjectResources() },
                tags = listOf("Resources")
            )
        )
    )
)