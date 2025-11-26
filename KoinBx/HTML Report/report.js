$(document).ready(function() {var formatter = new CucumberHTML.DOMFormatter($('.cucumber-report'));formatter.uri("C:/Users/Syed Irfan/eclipse-workspace/KoinBx/src/test/resources/Login.feature");
formatter.feature({
  "name": "Login functinoality",
  "description": "",
  "keyword": "Feature"
});
formatter.scenario({
  "name": "Login with valid credentials",
  "description": "",
  "keyword": "Scenario"
});
formatter.before({
  "status": "passed"
});
formatter.step({
  "name": "User is on login page",
  "keyword": "Given "
});
formatter.match({
  "location": "Login.user_is_on_login_page()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "Launch the url koinBX",
  "keyword": "When "
});
formatter.match({
  "location": "Registration.launch_the_url_koinBX()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "Click login button",
  "keyword": "And "
});
formatter.match({
  "location": "Login.click_login_button()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User enter login email",
  "keyword": "And "
});
formatter.match({
  "location": "Login.user_enter_login_email()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User enter login password",
  "keyword": "And "
});
formatter.match({
  "location": "Login.user_enter_login_password()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User click login",
  "keyword": "And "
});
formatter.match({
  "location": "Login.user_click_login()"
});
formatter.result({
  "status": "passed"
});
formatter.step({
  "name": "User verification otp",
  "keyword": "And "
});
formatter.match({
  "location": "Login.user_verification_otp()"
});
formatter.result({
  "error_message": "org.openqa.selenium.NoSuchElementException: no such element: Unable to locate element: {\"method\":\"xpath\",\"selector\":\"//button[text()\u003d\u0027Verify\u0027]\"}\n  (Session info: chrome\u003d142.0.7444.176)\nFor documentation on this error, please visit: https://www.selenium.dev/documentation/webdriver/troubleshooting/errors#no-such-element-exception\nBuild info: version: \u00274.18.1\u0027, revision: \u0027b1d3319b48\u0027\nSystem info: os.name: \u0027Windows 11\u0027, os.arch: \u0027amd64\u0027, os.version: \u002710.0\u0027, java.version: \u002711.0.20\u0027\nDriver info: org.openqa.selenium.chrome.ChromeDriver\nCommand: [662becdfb66e93f3f8d10b3068b3d4d9, findElement {using\u003dxpath, value\u003d//button[text()\u003d\u0027Verify\u0027]}]\nCapabilities {acceptInsecureCerts: false, browserName: chrome, browserVersion: 142.0.7444.176, chrome: {chromedriverVersion: 142.0.7444.175 (302067f14a4..., userDataDir: C:\\Users\\SYEDIR~1\\AppData\\L...}, fedcm:accounts: true, goog:chromeOptions: {debuggerAddress: localhost:55198}, goog:processID: 47512, networkConnectionEnabled: false, pageLoadStrategy: normal, platformName: windows, proxy: Proxy(), se:cdp: ws://localhost:55198/devtoo..., se:cdpVersion: 142.0.7444.176, setWindowRect: true, strictFileInteractability: false, timeouts: {implicit: 0, pageLoad: 300000, script: 30000}, unhandledPromptBehavior: dismiss and notify, webauthn:extension:credBlob: true, webauthn:extension:largeBlob: true, webauthn:extension:minPinLength: true, webauthn:extension:prf: true, webauthn:virtualAuthenticators: true}\nSession ID: 662becdfb66e93f3f8d10b3068b3d4d9\r\n\tat java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance0(Native Method)\r\n\tat java.base/jdk.internal.reflect.NativeConstructorAccessorImpl.newInstance(NativeConstructorAccessorImpl.java:62)\r\n\tat java.base/jdk.internal.reflect.DelegatingConstructorAccessorImpl.newInstance(DelegatingConstructorAccessorImpl.java:45)\r\n\tat java.base/java.lang.reflect.Constructor.newInstance(Constructor.java:490)\r\n\tat org.openqa.selenium.remote.ErrorCodec.decode(ErrorCodec.java:167)\r\n\tat org.openqa.selenium.remote.codec.w3c.W3CHttpResponseCodec.decode(W3CHttpResponseCodec.java:138)\r\n\tat org.openqa.selenium.remote.codec.w3c.W3CHttpResponseCodec.decode(W3CHttpResponseCodec.java:50)\r\n\tat org.openqa.selenium.remote.HttpCommandExecutor.execute(HttpCommandExecutor.java:190)\r\n\tat org.openqa.selenium.remote.service.DriverCommandExecutor.invokeExecute(DriverCommandExecutor.java:216)\r\n\tat org.openqa.selenium.remote.service.DriverCommandExecutor.execute(DriverCommandExecutor.java:174)\r\n\tat org.openqa.selenium.remote.RemoteWebDriver.execute(RemoteWebDriver.java:519)\r\n\tat org.openqa.selenium.remote.ElementLocation$ElementFinder$2.findElement(ElementLocation.java:165)\r\n\tat org.openqa.selenium.remote.ElementLocation.findElement(ElementLocation.java:59)\r\n\tat org.openqa.selenium.remote.RemoteWebDriver.findElement(RemoteWebDriver.java:356)\r\n\tat org.openqa.selenium.remote.RemoteWebDriver.findElement(RemoteWebDriver.java:350)\r\n\tat org.openqa.selenium.support.pagefactory.DefaultElementLocator.findElement(DefaultElementLocator.java:68)\r\n\tat org.openqa.selenium.support.pagefactory.internal.LocatingElementHandler.invoke(LocatingElementHandler.java:38)\r\n\tat com.sun.proxy.$Proxy20.click(Unknown Source)\r\n\tat org.utilities.ReusableClass.buttonClick(ReusableClass.java:71)\r\n\tat org.stepdefinition.Login.user_verification_otp(Login.java:81)\r\n\tat ✽.User verification otp(C:/Users/Syed Irfan/eclipse-workspace/KoinBx/src/test/resources/Login.feature:11)\r\n",
  "status": "failed"
});
formatter.step({
  "name": "User should navigate to dashboard",
  "keyword": "And "
});
formatter.match({
  "location": "Login.user_should_navigate_to_dashboard()"
});
formatter.result({
  "status": "skipped"
});
formatter.step({
  "name": "Close the tab",
  "keyword": "Then "
});
formatter.match({
  "location": "Login.close_the_tab()"
});
formatter.result({
  "status": "skipped"
});
formatter.after({
  "status": "passed"
});
formatter.after({
  "status": "passed"
});
});