package edu.hut.zh.test;

import java.util.*;
import java.util.stream.Collectors;

public class StreamDemo {
    public static void main(String[] args) {
        List<edu.hut.zh.test.Employee> employees = Arrays.asList(
                new edu.hut.zh.test.Employee("张三", "技术部", 28, 8000, 3, true),
                new edu.hut.zh.test.Employee("李四", "技术部", 35, 12000, 8, true),
                new edu.hut.zh.test.Employee("王五", "产品部", 30, 9000, 5, true),
                new edu.hut.zh.test.Employee("赵六", "市场部", 25, 6000, 2, true),
                new edu.hut.zh.test.Employee("钱七", "市场部", 40, 15000, 10, true),
                new edu.hut.zh.test.Employee("孙八", "技术部", 23, 5000, 1, false),
                new edu.hut.zh.test.Employee("周九", "产品部", 29, 8500, 4, true),
                new edu.hut.zh.test.Employee("吴十", "人事部", 32, 7500, 6, true),
                new edu.hut.zh.test.Employee("郑十一", "技术部", 35, 12000, 7, true),
                new edu.hut.zh.test.Employee("王十二", "财务部", 45, 10000, 15, true),
                new Employee("张三", "技术部", 28, 8000, 3, true) // 重复，用于distinct演示
        );
//        for (Employee s : employees) {
//            System.out.println(s);
//        }

        System.out.println("========== 1. 过滤操作 ==========");
        // 1.1 筛选工资大于10000的员工
        System.out.println("工资大于10000的员工：");
        employees.stream()
//                筛选工资大于10000的员工,其中用到lambda函数,e为参数
                .filter(e -> e.getSalary() > 10000)
                .forEach(System.out::println);

        System.out.println("\n========== 2. 映射操作 ==========");
        // 2.1 获取所有员工姓名
        System.out.println("所有员工姓名：");
        employees.stream()
                .map(Employee::getName)
                .forEach(System.out::println);

        // 2.2 获取所有部门的集合（去重）
        System.out.println("\n\n所有部门：");
        employees.stream()
                .map(Employee::getDepartment)
                .distinct()
                .forEach(System.out::println);

        // 2.3 计算每个员工的年薪（月薪*12）
        System.out.println("\n\n员工年薪列表：");
        employees.stream()
                .map(e -> e.getName() + "的年薪是:" + (e.getSalary() * 12))
                .forEach(System.out::println);

        System.out.println("\n========== 3. 排序操作 ==========");
        // 3.1 按工资升序排列
        System.out.println("按工资升序：");
        employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary))
                .forEach(System.out::println);

        // 3.2 按工资降序，工资相同按年龄升序
        System.out.println("\n按工资降序，年龄升序：");
        employees.stream()
                .sorted(
                        Comparator.comparing(Employee::getSalary)
                                .reversed()
                                .thenComparing(Employee::getAge)
                )
                .forEach(System.out::println);
        System.out.println("\n========== 4. 去重操作 ==========");
        // 4.1 根据姓名去重（需要Employee重写equals和hashCode）
        employees.stream()
                .distinct()
                .forEach(System.out::println);

        System.out.println("\n========== 5. 统计操作 ==========");
        // 5.1 统计员工总数
        long count = employees.stream()
                .count();
        System.out.println("员工总数为" + count);
        // 5.2 计算平均工资
        double ave_salary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);
        System.out.println("平均工资为" + ave_salary);
        // 5.3 计算最高工资
        double maxSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .max()
                .orElse(0);
        System.out.println("最高工资为:" + maxSalary);

        // 5.4 工资总和
        System.out.println("工资总和为:" + (
                employees.stream()
                        .mapToDouble(Employee::getSalary)
                        .sum()
        ));
        System.out.println("\n========== 6. 分组操作 ==========");
        // 6.1 按部门分组
//        使用map键值对,按部门分组,String为键,代表某一个部门,List<Employee>为值,存了多个Employee信息
        Map<String, List<Employee>> byDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
//        forEach嵌套
        byDept.forEach((dept, list) -> {
            System.out.println(dept + ":" + list.size() + "人");
            list.forEach(System.out::println);

        });
// 6.2 按部门统计人数和平均工资
        Map<String, Double> avgSalaryByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
        avgSalaryByDept.forEach((dept, avgSalary) -> {
            System.out.println(dept + "平均工资:" + avgSalary);
        });
        System.out.println("\n========== 7. 组合操作 ==========");
        // 7.1 找出每个部门工资最高的员工
        System.out.println("各部门工资最高的员工：");

        Map<String, Optional<Employee>> maxSalaryPeople = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
        maxSalaryPeople.forEach((dept, OptEmp) -> {
            System.out.println("\'" + dept + "\'部门员工最高工资为:" + OptEmp.get().getSalary());
        });

        // 7.2 获取工资前3名的员工
        System.out.println("\n工资前3名：");
        employees.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .limit(3)
                .forEach(System.out::println);

        System.out.println("\n========== 8. 匹配和查找 ==========");
        // 8.1 判断是否所有员工都在职
        boolean allActivity = employees.stream()
                .allMatch(Employee::isFullTime);
        System.out.println("是否全部在职:" + allActivity);

        // 8.2 是否存在工资低于5000的员工
        boolean hasLowSalary = employees.stream()
                .allMatch(e -> e.getSalary() > 5000);
        System.out.println("是否有低于5000工资的人:" + hasLowSalary);

        // 8.3 查找工资最高的员工（Optional处理）
        Optional<Employee> maxSalaryEmp = employees.stream()
                .max(Comparator.comparing(Employee::getSalary));
        System.out.println("工资最高的员工是:" + maxSalaryEmp.get().getName() + "  他的工资是:" + maxSalaryEmp.get().getSalary());


        System.out.println("\n========== 9. 收集为集合 ==========");
        // 9.1 收集工资大于8000的员工姓名

        List<String> salaryHigherEmp = employees.stream()
                .filter(e -> e.getSalary() > 8000)
                .map(Employee::getName)
                .collect(Collectors.toList());
        System.out.println("工资大于8000的人:" + salaryHigherEmp);

        // 9.2 收集员工姓名为Set（自动去重）
        Set<String> empName = employees.stream()
                .map(Employee::getName)
                .collect(Collectors.toSet());

        System.out.println("所有员工姓名:" + empName);

        // 10.1 计算各部门在职员工的平均工资，并只显示平均工资>8000的部门
        System.out.println("在职员工平均工资超过8000的部门：");
        employees.stream()
//                筛选在职员工
                .filter(Employee::isFullTime)
//                按部门分类并求出平均工资
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)))
                .entrySet().stream()
                .filter(e -> e.getValue() > 8000)
                .forEach(
                        e -> System.out.println(e.getKey() + "平均工资:" + e.getValue())
                );

        // 10.2 找出工作年限超过5年且在职的员工，按工资降序排列
        System.out.println("\n工作年限超过5年且在职的员工（按工资降序）：");

        employees.stream()
                .filter(e -> e.getYearsOfService() >= 5 && e.isFullTime())
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .forEach(System.out::println);
        List<Integer> list = new ArrayList<>();
        list.add(1);

        list.add(2);
        list.add(3);
        list.add(4);
        Map<Integer, Integer> collect = list.stream().collect(Collectors.toMap(i -> i, i -> i * i));
        collect.forEach((k, v) -> System.out.println(k + ":" + v));
    }
}
