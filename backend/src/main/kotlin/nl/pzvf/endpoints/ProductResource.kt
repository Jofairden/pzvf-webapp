package nl.pzvf.endpoints

import jakarta.inject.Inject
import jakarta.ws.rs.*
import jakarta.ws.rs.core.MediaType
import nl.pzvf.domain.FakeProductRepository
import nl.pzvf.domain.Stamp
import nl.pzvf.domain.Auction

@Path("/products")
class ProductResource {
    lateinit var repository: FakeProductRepository

    @Inject
    constructor(repository: FakeProductRepository) {
        this.repository = repository
    }

    @GET
    @Path("/stamps")
    @Produces(MediaType.APPLICATION_JSON)
    fun getStamps(): List<Stamp> {
        return repository.getStamps()
    }

    @GET
    @Path("/auctions")
    @Produces(MediaType.APPLICATION_JSON)
    fun getAuctions(): List<Auction> {
        return repository.getAuctions()
    }
}