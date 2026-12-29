@RestController
class app{
    @RequestMapping("/")
    String home() {
        return "Hello World!"
    }
}