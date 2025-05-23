package cn.szhg.test.eneity;


import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@TableName("Teacher")
@AllArgsConstructor
@NoArgsConstructor
@Accessors(chain=true)
public class Tercher {

    private String id;

    private String name;

    private String teacherCourse;
}
