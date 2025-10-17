package com.bk.service.impl;

import com.bk.constant.StatusConstant;
import com.bk.context.BaseContext;
import com.bk.entity.AddressBook;
import com.bk.mapper.AddressBookMapper;
import com.bk.service.AddressBookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.validation.groups.Default;
import java.util.List;

@Service
public class AddressBookServiceImpl implements AddressBookService {
    @Autowired
    private AddressBookMapper addressBookMapper;

    public void addAddressBook(AddressBook addressBook) {
        Long userId = BaseContext.getCurrentId();
        addressBook.setUserId(userId);
        addressBook.setIsDefault(StatusConstant.DISABLE);
        addressBookMapper.addAddressBook(addressBook);
    }


    public List<AddressBook> list() {
        Long userId = BaseContext.getCurrentId();
        List<AddressBook> addressBookList = addressBookMapper.list(userId);
        return addressBookList;
    }

    public AddressBook getDefault() {
        Long userId = BaseContext.getCurrentId();
        AddressBook addressBook = addressBookMapper.getDefault(userId);
        return addressBook;
    }


    public void update(AddressBook addressBook) {
        addressBookMapper.update(addressBook);
    }


    public AddressBook selectById(Integer id) {
        AddressBook addressBook=addressBookMapper.selectById(id);
        return addressBook;
    }


    public void deleteById(Integer id) {
        addressBookMapper.deleteById(id);
    }


    @Transactional
    public void updateDefault(Integer id) {
        Long userId = BaseContext.getCurrentId();
        addressBookMapper.cleanDefault(userId);
        addressBookMapper.updateDefault(id);
    }
}
