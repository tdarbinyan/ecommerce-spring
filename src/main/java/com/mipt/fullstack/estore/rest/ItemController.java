package com.mipt.fullstack.estore.rest;

import com.mipt.fullstack.estore.data.Item;
import com.mipt.fullstack.estore.services.api.ItemService;
import com.mipt.fullstack.estore.services.dto.ItemDto;
import com.mipt.fullstack.estore.services.implementations.ItemServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@Configuration
@RestController
@RequestMapping("/api/items")
public class ItemController implements WebMvcConfigurer {

    private final ItemServiceImpl itemService = new ItemServiceImpl();

    @Override
    public void addCorsMappings(final CorsRegistry registry) {
        registry.addMapping("/**").allowedOrigins("http://localhost:3000");
    }

    @GetMapping("/")
    public ResponseEntity<List<ItemDto>> getAllItems() {
        List<ItemDto> items = itemService.getAllItems();
        return ResponseEntity.ok(items);
    }

    @PostMapping("/add")
    public ResponseEntity<ItemDto> createItem(@RequestParam ItemDto itemDto) {
        ItemDto return_item = itemService.createItem(itemDto);
        if (return_item == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(return_item);
    }

//    @GetMapping("/add")
//    public ResponseEntity<String> addUser(@RequestBody ItemDto item) {
//        itemService.save(item);
//        System.out.println("Received");
//        return ResponseEntity.ok("Item added successfully!");
//    }
//
//    @GetMapping("/getall")
//    public ResponseEntity<List<Item>> getAllItems() {
//        System.out.println("getall");
//        return ResponseEntity.ok(itemRepo.findAll());
//    }
//
//    @GetMapping("/test")
//    public ResponseEntity<String> gettest() {
//        System.out.println("test");
//        return ResponseEntity.ok("test");
//    }
//
//    @GetMapping("/{subjectId}")
//    public ResponseEntity<ItemDto> getSubjectById(@PathVariable Long subjectId) {
//        ItemDto subject = subjectService.getSubjectById(subjectId);
//        if (subject != null) {
//            return ResponseEntity.ok(subject);
//        } else {
//            return ResponseEntity.notFound().build();
//        }
//    }
}
