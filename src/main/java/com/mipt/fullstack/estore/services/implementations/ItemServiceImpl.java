package com.mipt.fullstack.estore.services.implementations;

import com.mipt.fullstack.estore.data.Item;
import com.mipt.fullstack.estore.repository.ItemRepository;
import com.mipt.fullstack.estore.services.api.ItemService;
import com.mipt.fullstack.estore.services.converters.ItemConverter;
import com.mipt.fullstack.estore.services.dto.ItemDto;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.repository.query.FluentQuery;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class ItemServiceImpl implements ItemService {
    private ItemRepository itemRepository;
    private ItemConverter itemConverter;
    public ItemDto createItem(ItemDto itemDto) {
        Item item = itemConverter.toEntity(itemDto);
        Item savedItem = itemRepository.save(item);
        System.out.println("added and item");
        return itemConverter.toDto(savedItem);
    }

    @Override
    public ItemDto getItemById(Long itemId) {
        Item item = itemRepository.findById(itemId).orElse(null);
        return itemConverter.toDto(item);
    }

    @Override
    public ItemDto updateItem(Long itemId, ItemDto itemDto) {
        Item existingItem = itemRepository.findById(itemId).orElse(null);
        if (existingItem == null) {
            return null;
        }
        existingItem.setId(itemDto.getId());
        existingItem.setName(itemDto.getName());
        existingItem.setImage(itemDto.getImage());
        existingItem.setSize(itemDto.getSize());
        existingItem.setPrice(itemDto.getPrice());
        existingItem.setTag(itemDto.getTag());

        Item updatedItem = itemRepository.save(existingItem);
        return itemConverter.toDto(updatedItem);
    }

    @Override
    public void deleteItem(Long itemId) {
        itemRepository.deleteById(itemId);
    }

    @Override
    public List<ItemDto> getAllItems() {
        return itemRepository.findAll()
                .stream()
                .map(itemConverter::toDto)
                .toList();
    }
}
