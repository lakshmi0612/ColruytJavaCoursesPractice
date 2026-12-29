package com.pluralsight.SessionScope;
import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public String addProduct(@RequestParam String product) {

        cartService.addProduct(product);

        return product + " added to cart";
    }

    @GetMapping
    public List<String> getCart() {
        return cartService.getProducts();
    }

    @DeleteMapping("/remove")
    public String removeProduct(@RequestParam String product) {

        cartService.removeProduct(product);

        return product + " removed from cart";
    }

    @DeleteMapping("/clear")
    public String clearCart() {

        cartService.clearCart();

        return "Cart cleared";
    }
}
