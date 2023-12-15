package com.mipt.fullstack.estore.services.converters;

import com.mipt.fullstack.estore.data.Item;
import com.mipt.fullstack.estore.services.dto.ItemDto;
import org.springframework.stereotype.Component;

@Component
public class ItemConverter {
    public ItemDto toDto(Item item) {
        ItemDto itemDto = new ItemDto();
        itemDto.setId(item.getId());
        itemDto.setName(item.getName());
        itemDto.setImage(item.getImage());
        itemDto.setSize(item.getSize());
        itemDto.setTag(item.getTag());
        itemDto.setPrice(item.getPrice());
        return itemDto;
    }

    public Item toEntity(ItemDto itemDto) {
        Item item = new Item();
        item.setId(itemDto.getId());
        item.setName(itemDto.getName());
        item.setImage(itemDto.getImage());
        item.setSize(itemDto.getSize());
        item.setTag(itemDto.getTag());
        item.setPrice(itemDto.getPrice());
        return item;
    }
}
