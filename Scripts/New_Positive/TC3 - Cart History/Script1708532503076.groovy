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

WebUI.openBrowser('https://katalon-demo-cura.herokuapp.com/#appointment')

WebUI.maximizeWindow()

WebUI.click(findTestObject('Shortcut_Login_TC1/a_Make_Appointment'))

WebUI.setText(findTestObject('Shortcut_Login_TC1/input_Username'), 'John Doe')

WebUI.setEncryptedText(findTestObject('Shortcut_Login_TC1/Input_Password'), 'g3/DOGG74jC3Flrr3yH+3D/yKbOqqUNM')

WebUI.click(findTestObject('Shortcut_Login_TC1/Btn_Login'))

WebUI.click(findTestObject('Shortcut_Make Appointment_TC2/Facility'))

WebUI.click(findTestObject('Shortcut_Make Appointment_TC2/ClickBtn_Tokyo CURAHealthCare Center'))

WebUI.click(findTestObject('Shortcut_Make Appointment_TC2/ClickBtn_HealthCare PRogram'))

WebUI.click(findTestObject('Shortcut_Make Appointment_TC2/Click_VisitDate'))

WebUI.setText(findTestObject('Shortcut_Make Appointment_TC2/Click_VisitDate'), '21/02/2024')

WebUI.click(findTestObject('Shortcut_Make Appointment_TC2/Clickbtn_Comment'))

WebUI.setText(findTestObject('Shortcut_Make Appointment_TC2/Clickbtn_Comment'), 'Saya ingin checkup ')

WebUI.click(findTestObject('Shortcut_Make Appointment_TC2/ClickBtn_BookAppointment'))

WebUI.click(findTestObject('Shortcut_CartHistory'))

WebUI.click(findTestObject('Shortcut_HistoryCart/ClickBtnHistoryCart'))

WebUI.closeBrowser()

