package com.mipt.fullstack.estore.services.api;

import com.mipt.fullstack.estore.services.dto.ItemDto;
import org.springframework.stereotype.Service;
import java.util.List;

public interface ItemService {

    ItemDto createItem(ItemDto itemDto);
    ItemDto getItemById(Long itemId);
    ItemDto updateItem(Long itemId, ItemDto itemDto);
    void deleteItem(Long itemId);
    List<ItemDto> getAllItems();

}
