package com.bk.service;

import com.bk.entity.AddressBook;

import java.util.List;

public interface AddressBookService {

    void addAddressBook(AddressBook addressBook);

    List<AddressBook> list();

    AddressBook getDefault();

    void update(AddressBook addressBook);

    AddressBook selectById(Integer id);

    void deleteById(Integer id);

    void updateDefault(Integer id);
}
