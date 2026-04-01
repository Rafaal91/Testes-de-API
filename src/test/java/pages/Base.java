package pages;

import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.restassured.RestAssured;



//Classe para organização e centralização de Metodos comuns

public abstract class Base {
	
	private static ExtentReports extent;
    private static ExtentTest test;


	
	@BeforeClass
    public static void UrlBase() {
        RestAssured.baseURI = "https://dummyjson.com";
        
     // Configuração do ExtentReports
        ExtentSparkReporter htmlReporter = new ExtentSparkReporter("report.html");
        extent = new ExtentReports();
        extent.attachReporter(htmlReporter);
        
    }
	
    @AfterClass
    public static void tearDown() {
        // Finaliza e salva o relatório
        extent.flush();
    }
	


    /**
     * Método utilitário para executar testes com ExtentReports.
     * @param testName Nome do caso de teste
     * @param runnable Código do teste (lambda)
     */
    protected void runTest(String testName, Runnable runnable) {
        test = extent.createTest(testName);

        try {
            runnable.run(); // Executa o código do teste
            test.pass("Teste '" + testName + "' passou com sucesso ✅");
        } catch (AssertionError | Exception e) {
            test.fail("Teste '" + testName + "' falhou ❌: " + e.getMessage());
            throw e; // relança para o JUnit marcar como falha também
        }
    }

        
        


}
    


