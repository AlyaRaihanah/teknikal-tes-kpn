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
import com.kms.katalon.core.util.KeywordUtil as KeywordUtil

//Membuka Browser Baru
WebUI.openBrowser('')

//Ke halaman login
WebUI.navigateToUrl('https://the-internet.herokuapp.com/login')

//Memasukkan Username
WebUI.setText(findTestObject('Page_The Internet/input_Username'), Username)

//Memasukan Password
WebUI.setText(findTestObject('Page_The Internet/input_Password'), WrongPassword)

//Click Button untuk proses login
WebUI.click(findTestObject('Page_The Internet/i_Login'))

//ambil value pesan message
returnMessage = WebUI.getText(findTestObject('Page_The Internet/Page_The Internet/Flash Message'))

WebUI.comment(returnMessage)

// Validasi apakah flash message mengandung teks user salah password. untuk jaga-jaga jika QA menggunakan data login yang tidak sesuai dengan case ini
if (returnMessage.contains('Your password is invalid!')) {
    KeywordUtil.markPassed("Password Salah. $returnMessage.")
} else {
    KeywordUtil.markFailed("anda menggunakan data yang tidak sesuai. $returnMessage Silahkan Gunakan Password yang salah untuk menjalankan case ini")
}

