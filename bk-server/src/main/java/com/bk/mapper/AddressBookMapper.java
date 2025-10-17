package com.bk.mapper;

import com.bk.entity.AddressBook;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface AddressBookMapper {

    void addAddressBook(AddressBook addressBook);

    @Select("select * from address_book where user_id=#{userId}")
    List<AddressBook> list(Long userId);

    @Select("select * from address_book where user_id=#{userId} and is_default=1")
    AddressBook getDefault(Long userId);

    @Update("UPDATE address_book " +
            "SET consignee = #{consignee}, " +
            "sex = #{sex}, " +
            "phone = #{phone}, " +
            "province_code = #{provinceCode}, " +
            "province_name = #{provinceName}, " +
            "city_code = #{cityCode}, " +
            "city_name = #{cityName}, " +
            "district_code = #{districtCode}, " +
            "district_name = #{districtName}, " +
            "detail = #{detail}, " +
            "label = #{label}, " +
            "is_default = #{isDefault} " +
            "WHERE user_id = #{userId}")
    void update(AddressBook addressBook);

    @Select("select * from address_book where id=#{id}")
    AddressBook selectById(Integer id);

    @Delete("delete from address_book where id=#{id}")
    void deleteById(Integer id);

    @Update("update address_book set is_default=0 where user_id=#{userId}")
    void cleanDefault(Long userId);

    @Update("update address_book set is_default=1 where id=#{id}")
    void updateDefault(Integer id);

    @Select("select * from address_book where id=#{id}")
    AddressBook selectByAddressId(Long addressBookId);
}
