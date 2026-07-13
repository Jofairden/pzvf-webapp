import io.quarkus.test.junit.QuarkusTest
import io.restassured.RestAssured
import org.junit.jupiter.api.Test

@QuarkusTest
class ProductResourceTest {
    @Test
    fun testGetStamps() {
        RestAssured.given()
            .`when`()
            .get("/products/stamps")
            .then()
            .statusCode(200)
    }

    @Test
    fun testGetAuctions() {
        RestAssured.given()
            .`when`()
            .get("/products/auctions")
            .then()
            .statusCode(200)
    }
}