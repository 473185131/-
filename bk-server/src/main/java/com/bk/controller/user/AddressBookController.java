package com.bk.controller.user;

import com.bk.entity.AddressBook;
import com.bk.result.Result;
import com.bk.service.AddressBookService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@Api(tags = "用户地址接口")
@RequestMapping("/user/addressBook")
public class AddressBookController {
    @Autowired
    private AddressBookService addressBookService;

    @PostMapping
    @ApiOperation("添加用户地址")
    public Result addAddressBook(@RequestBody AddressBook addressBook) {
        log.info("添加用户地址，参数为：{}", addressBook);
        addressBookService.addAddressBook(addressBook);
        return Result.success();
    }

    @GetMapping("/list")
    @ApiOperation("查询用户地址")
    public Result<List<AddressBook>> getAddressBook() {
        List<AddressBook> addressBookList = addressBookService.list();
        return Result.success(addressBookList);
    }

    @GetMapping("/default")
    @ApiOperation("查询默认地址")
    public Result<AddressBook> getDefaultAddressBook() {
        AddressBook addressBook = addressBookService.getDefault();
        return Result.success(addressBook);
    }

    @PutMapping
    @ApiOperation("修改地址")
    public Result<Integer> updateAddressBook(@RequestBody AddressBook addressBook) {
        addressBookService.update(addressBook);
        return Result.success();
    }

    @GetMapping("/{id}")
    @ApiOperation("根据id查询地址")
    public Result<AddressBook> getAddressBookById(@PathVariable("id") Integer id) {
        AddressBook addressBook = addressBookService.selectById(id);
        return Result.success(addressBook);
    }

    @DeleteMapping
    @ApiOperation("根据id删除地址")
    public Result<Integer> deleteAddressBookById(Integer id) {
        addressBookService.deleteById(id);
        return Result.success();
    }

    @PutMapping("/default")
    @ApiOperation("设置默认地址")
    public Result<Integer> updateDefaultAddressBook(@RequestBody AddressBook addressBook) {
        Integer id = Math.toIntExact(addressBook.getId());
        addressBookService.updateDefault(id);
        return Result.success();
    }

}
