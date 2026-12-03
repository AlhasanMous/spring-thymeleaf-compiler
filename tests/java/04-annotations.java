@Controller
@RequestMapping("/products")
class ProductController {

    @GetMapping("/all")
    public String list() {
        return "products";
    }

    @RequestMapping(
            value = "/add",
            method = "POST"
    )
    public String add(
            @ModelAttribute Product product
    ) {
        return "success";
    }
}