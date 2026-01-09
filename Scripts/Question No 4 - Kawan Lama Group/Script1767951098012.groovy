import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

// --- BAGIAN 1: LOGIN (TC-01) ---
WebUI.openBrowser('https://katalon-demo-cura.herokuapp.com/')
WebUI.maximizeWindow()

WebUI.click(findTestObject('Common_UI/btn_MenuHamburger'))
WebUI.click(findTestObject('Page_Login/btn_Login_Menu')) // Navigasi ke hal login

WebUI.setText(findTestObject('Page_Login/input_Username'), 'John Doe')
WebUI.setEncryptedText(findTestObject('Page_Login/input_Password'), 'g3/DOG9Bb6M=') // "ThisIsNotAPassword"
WebUI.click(findTestObject('Page_Login/btn_Login'))

// Verifikasi Berhasil Login (Masuk ke halaman Appointment)
WebUI.verifyElementPresent(findTestObject('Page_Appointment/select_Facility'), 5)

// --- BAGIAN 2: MAKE APPOINTMENT (TC-05) ---
WebUI.selectOptionByLabel(findTestObject('Page_Appointment/select_Facility'), 'Seoul CURA Healthcare Center', false)
WebUI.check(findTestObject('Page_Appointment/chk_Readmission'))
WebUI.click(findTestObject('Page_Appointment/radio_Medicare'))
WebUI.setText(findTestObject('Page_Appointment/input_VisitDate'), '25/12/2025')
WebUI.setText(findTestObject('Page_Appointment/txt_Comment'), 'Automated Booking Test')
WebUI.click(findTestObject('Page_Appointment/btn_BookAppointment'))

// Verifikasi Konfirmasi Pesanan
WebUI.verifyElementText(findTestObject('Page_Confirmation/lbl_Confirmation'), 'Appointment Confirmation')

// --- BAGIAN 3: LOGOUT (TC-04) ---
WebUI.click(findTestObject('Common_UI/btn_MenuHamburger'))
WebUI.click(findTestObject('Common_UI/btn_Logout'))

// Verifikasi Kembali ke Halaman Utama
WebUI.verifyElementPresent(findTestObject('Page_Login/btn_Login_Menu'), 5)
WebUI.closeBrowser()


