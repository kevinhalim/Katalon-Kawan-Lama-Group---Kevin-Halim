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
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.util.KeywordUtil

// Variabel data pengujian
String targetUsername = 'testuser123'

// --- 1. POST: Create User ---
def responseCreate = WS.sendRequest(findTestObject('User_API/Create_User', [('username') : targetUsername]))

// Verifikasi Status 200 OK
WS.verifyResponseStatusCode(responseCreate, 200)
KeywordUtil.logInfo("User Berhasil Dibuat")


// --- 2. GET: Get User by Username ---
def responseGet = WS.sendRequest(findTestObject('User_API/Get_User_By_Username', [('username') : targetUsername]))

// Verifikasi Status 200 dan Username sesuai
WS.verifyResponseStatusCode(responseGet, 200)
WS.verifyElementPropertyValue(responseGet, 'username', targetUsername)
KeywordUtil.logInfo("Data User Ditemukan")


// --- 3. PUT: Update User ---
def responseUpdate = WS.sendRequest(findTestObject('User_API/Update_User', [('username') : targetUsername]))

// Verifikasi Status 200 OK
WS.verifyResponseStatusCode(responseUpdate, 200)
KeywordUtil.logInfo("Data User Berhasil Diperbarui")

// Verifikasi akhir: Ambil kembali data untuk memastikan perubahan
def responseGetFinal = WS.sendRequest(findTestObject('User_API/Get_User_By_Username', [('username') : targetUsername]))
WS.verifyElementPropertyValue(responseGetFinal, 'firstName', 'John Updated')

