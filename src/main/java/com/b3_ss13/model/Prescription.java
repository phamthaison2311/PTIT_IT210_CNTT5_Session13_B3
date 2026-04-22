package com.b3_ss13.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Tại sao thiếu CascadeType.ALL lại gây lỗi TransientObjectException?
 * Trạng thái Transient: Khi bạn tạo một Object mới bằng từ khóa new,
 * nó ở trạng thái "Transient" (tạm thời) — nghĩa là Hibernate chưa hề biết
 * đến sự tồn tại của nó trong Database.
 *
 * Lỗi tham chiếu: Khi bạn lưu Prescription, nhưng bên trong nó chứa một danh sách
 * PrescriptionDetail cũng đang ở trạng thái Transient. Hibernate sẽ không biết phải làm gì với những
 * "đối tượng lạ" này nếu không được chỉ dẫn.
 *
 * Vai trò của Cascade: CascadeType.ALL đóng vai trò "lan tỏa" hành động. Khi bạn ra lệnh save()
 * đơn thuốc cha, Hibernate sẽ tự động thực hiện lệnh save() cho tất cả các chi tiết thuốc con bên trong.
 */

@Entity
@Table(name = "prescriptions")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Prescription {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToMany(mappedBy = "prescription",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY,
            orphanRemoval = true)
    private List<PrescriptionDetail> details = new ArrayList<>();

    public void addDetail(PrescriptionDetail detail) {
        details.add(detail);
        detail.setPrescription(this);
    }

}
